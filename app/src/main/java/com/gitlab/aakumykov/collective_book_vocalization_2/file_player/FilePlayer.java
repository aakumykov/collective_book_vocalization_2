package com.gitlab.aakumykov.collective_book_vocalization_2.file_player;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.Log;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.ExceptionUtils;

import java.io.File;

public class FilePlayer implements iFilePlayer {

    private static final String TAG = FilePlayer.class.getSimpleName();
    private Context mContext;
    private MediaPlayer mMediaPlayer;


    public FilePlayer(@NonNull Context context) {
        mContext = context;
    }

    public void release() {
        stop();
        mContext = null;
    }


    public void play(@NonNull String fileName, @NonNull Callbacks callbacks) {
        try {
            Uri myUri = Uri.fromFile(new File(fileName));

            mMediaPlayer = new MediaPlayer();

            mMediaPlayer.setAudioAttributes(
                    new AudioAttributes.Builder()
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .build()
            );

            mMediaPlayer.setDataSource(mContext, myUri);

            mMediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                @Override
                public boolean onError(MediaPlayer mp, int what, int extra) {
                    String errorMsg = "MediaPlayer error, what: "+what+", extra: "+extra;
                    Log.e(TAG, errorMsg);
                    callbacks.onPlayError(errorMsg);
                    return true;
                }
            });

            mMediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    callbacks.onPlayComplete();
                }
            });

            mMediaPlayer.prepare();

            mMediaPlayer.start();
        }
        catch (Exception e) {
            String errorMsg = ExceptionUtils.getMessage(e);
            Log.e(TAG, errorMsg, e);
            callbacks.onPlayError(errorMsg);
        }
    }

    public void pause() {
        if (null != mMediaPlayer)
            mMediaPlayer.pause();
    }

    public void resume() {
        if (null != mMediaPlayer)
            mMediaPlayer.start();
    }

    public void stop() {
        mMediaPlayer.stop();
        mMediaPlayer.release();
        mMediaPlayer = null;
    }
}
