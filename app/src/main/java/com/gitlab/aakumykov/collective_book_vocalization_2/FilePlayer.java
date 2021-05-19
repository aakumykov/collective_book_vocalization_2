package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.app.Application;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.Log;

import androidx.annotation.NonNull;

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
    private final iFilePlayerCallbacks mCallbacks;
    private MediaPlayer mMediaPlayer;


    public FilePlayer(@NonNull Context applicationContext, @NonNull iFilePlayerCallbacks callbacks) {

        if (applicationContext instanceof Application)
            mApplicationContext = applicationContext;
        else
            throw new IllegalArgumentException("Конструктору необходим ApplicationContext");

        mCallbacks = callbacks;
    }


    public void playFile(@NonNull String fileName) {

        try {
            Uri myUri = Uri.fromFile(new File(fileName));

            mMediaPlayer = new MediaPlayer();

            mMediaPlayer.setOnCompletionListener(mp -> mCallbacks.onStopped());

            mMediaPlayer.setOnErrorListener((mp, what, extra) -> {
                mCallbacks.onPlayError(mApplicationContext.getResources().getString(R.string.FILE_PLAYER_play_error));
                Log.e(TAG, "MediaPlayer error, what: "+what+", extra: "+extra);
                return true;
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

            mCallbacks.onStarted();
        }
        catch (Exception e) {
            Log.e(TAG, ExceptionUtils.getMessage(e), e);
            mCallbacks.onPlayError(ExceptionUtils.getMessage(e));
        }
    }

    public void pause() {
        if (null != mMediaPlayer) {
            mMediaPlayer.pause();
            mCallbacks.onPaused();
        }
    }

    public boolean isActive() {
        return null != mMediaPlayer && mMediaPlayer.isPlaying();
    }
}
