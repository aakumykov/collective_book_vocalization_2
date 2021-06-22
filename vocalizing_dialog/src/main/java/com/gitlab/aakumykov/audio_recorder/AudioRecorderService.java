package com.gitlab.aakumykov.audio_recorder;

import android.app.Service;
import android.content.Intent;
import android.media.MediaRecorder;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.gitlab.aakumykov.helpers_module.NotificationHelper;

import java.io.IOException;

public class AudioRecorderService extends Service {

    private static final String TAG = AudioRecorderService.class.getSimpleName();

    public static final String FILE_NAME = "FILE_NAME";

    public static final int CHANNEL_NAME_RESOURCE_ID = R.string.CHANNEL_name; // TODO: русский язык
    public static final String CHANNEL_ID = "service3_notifications";

    public static final int NOTIFICATION_ID = 3;
    private static final int NOTIFICATION_TITLE_RESOURCE_ID = R.string.NOTIFICATION_title;
    private static final int NOTIFICATION_TEXT_RESOURCE_ID = R.string.NOTIFICATION_text;

    private MutableLiveData<eServiceState> mServiceStateLiveData;

    private MediaRecorder mMediaRecorder;


    public AudioRecorderService() {

        prepareLiveData();
    }



    @Override
    public void onCreate() {
        super.onCreate();

        NotificationHelper.createNotificationChannel(
                getApplicationContext(),
                CHANNEL_ID,
                getString(CHANNEL_NAME_RESOURCE_ID)
        );

        startForeground(
                NOTIFICATION_ID,
                NotificationHelper.createOngoingNotification(
                        getApplicationContext(),
                        CHANNEL_ID,
                        getString(NOTIFICATION_TITLE_RESOURCE_ID),
                        getString(NOTIFICATION_TEXT_RESOURCE_ID),
                        R.drawable.ic_baseline_mic_24
                )
        );
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {

        prepareMediaRecorder(intent);

        startRecording();

        return super.onStartCommand(intent, flags, startId);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        stopRecording();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return new Binder(this);
    }

    @Override
    public boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }



    public void startRecording() {

        mMediaRecorder.start();

        mServiceStateLiveData.postValue(eServiceState.RUNNING);
    }

    public void stopRecording() {

        mMediaRecorder.stop();
        mMediaRecorder.release();

        mServiceStateLiveData.postValue(eServiceState.STOPPED);
    }



    public LiveData<eServiceState> getServiceStateLiveData() {
        return mServiceStateLiveData;
    }

    public boolean isRecordingNow() {
        return eServiceState.RUNNING.equals(mServiceStateLiveData.getValue());
    }



    private void prepareLiveData() {

        mServiceStateLiveData = new MutableLiveData<>();
        mServiceStateLiveData.postValue(eServiceState.INITIAL);
    }

    private void prepareMediaRecorder(Intent intent) {

        String fileName = intent.getStringExtra(FILE_NAME).trim();
        if (TextUtils.isEmpty(fileName))
            throw new IllegalArgumentException("There is no "+FILE_NAME+" value in Intent");

        mMediaRecorder = new MediaRecorder();

        mMediaRecorder.setAudioSource(MediaRecorder.AudioSource.MIC);
        mMediaRecorder.setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP);
        mMediaRecorder.setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB);

        mMediaRecorder.setOutputFile(fileName);

        try {
            mMediaRecorder.prepare();
        } catch (IOException e) {
            Log.e(TAG, "Failed preparing media recorder", e);
        }
    }

    public static class Binder extends android.os.Binder {

            private final AudioRecorderService mAudioRecorderService;

            public Binder(AudioRecorderService myService) {
                mAudioRecorderService = myService;
            }

            public AudioRecorderService getService() {
                return mAudioRecorderService;
            }
    }
}