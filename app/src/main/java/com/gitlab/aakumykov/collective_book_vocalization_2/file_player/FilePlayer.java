package com.gitlab.aakumykov.collective_book_vocalization_2.file_player;

import android.app.Application;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.Log;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.ExceptionUtils;
import com.gitlab.aakumykov.collective_book_vocalization_2.file_player.events.FilePlayerErrorEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.file_player.events.FilePlayerPauseEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.file_player.events.FilePlayerStartEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.file_player.events.FilePlayerStopEvent;

import org.greenrobot.eventbus.EventBus;

import java.io.File;

public class FilePlayer {

    public interface iFilePlayerCallbacks {
        void onStarted();
        void onPaused();
        void onStopped();
        void onPlayError(String errorMsg);
    }

    private static final String TAG = FilePlayer.class.getSimpleName();
    private final Context mApplicationContext;
    private MediaPlayer mMediaPlayer;
    private final EventBus mEventBus = EventBus.getDefault();


    public FilePlayer(@NonNull Context applicationContext) {

        if (applicationContext instanceof Application)
            mApplicationContext = applicationContext;
        else
            throw new IllegalArgumentException("Конструктору необходим ApplicationContext");

        mEventBus.register(this);
    }

    public void release() {
        mEventBus.unregister(this);
        stop();
    }


    public void play(@NonNull String fileName) {
        try {
            Uri myUri = Uri.fromFile(new File(fileName));

            mMediaPlayer = new MediaPlayer();

            mMediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    mEventBus.post(new FilePlayerStopEvent());
                }
            });

            mMediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                @Override
                public boolean onError(MediaPlayer mp, int what, int extra) {
                    mEventBus.post(new FilePlayerErrorEvent("MediaPlayer error, what: "+what+", extra: "+extra));
                    return true;
                }
            });

            mMediaPlayer.setAudioAttributes(
                    new AudioAttributes.Builder()
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .build()
            );

            mMediaPlayer.setDataSource(mApplicationContext, myUri);

            mMediaPlayer.prepare();

            mMediaPlayer.start();

            mEventBus.post(new FilePlayerStartEvent());
        }
        catch (Exception e) {
            Log.e(TAG, ExceptionUtils.getMessage(e), e);
            mEventBus.post(new FilePlayerErrorEvent(ExceptionUtils.getMessage(e)));
        }
    }

    public void pause() {
        if (null != mMediaPlayer) {
            mMediaPlayer.pause();
            mEventBus.post(new FilePlayerPauseEvent());
        }
    }

    public void stop() {
        mMediaPlayer.stop();
        mMediaPlayer.release();
        mMediaPlayer = null;
    }
}
