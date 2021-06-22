package com.gitlab.aakumykov.uploading_service;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gitlab.aakumykov.helpers_module.NotificationHelper;
import com.gitlab.aakumykov.uploading_service.events.FileUploadErrorEvent;
import com.gitlab.aakumykov.uploading_service.events.FileUploadSuccessEvent;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

import java.io.File;

public class UploadingService extends IntentService {

    private static final String TAG = UploadingService.class.getSimpleName();

    private static final String ACTION_UPLOAD_FILE = "com.gitlab.aakumykov.uploading_service.action.UPLOAD_FILE";
    private static final String EXTRA_FILE_NAME = "com.gitlab.aakumykov.uploading_service.extra.FILE_NAME";
    private static final String EXTRA_FILE_PATH = "com.gitlab.aakumykov.uploading_service.extra.FILE_PATH";

    public static final int NOTIFICATION_ID = 1;
    public static final String CHANNEL_ID = "uploading_notifications";

    private final FirebaseStorage mFirebaseStorage = FirebaseStorage.getInstance();
    private final StorageReference mStorageReference = mFirebaseStorage.getReference("book_vocalization");

    private final EventBus mEventBus = EventBus.getDefault();


    public UploadingService() {
        super(UploadingService.class.getSimpleName());
    }


    public static void startUploadingFile(Context context, String fileName, String filePath) {

        Intent intent = new Intent(context, UploadingService.class);

        intent.setAction(ACTION_UPLOAD_FILE);

        intent.putExtra(EXTRA_FILE_NAME, fileName);
        intent.putExtra(EXTRA_FILE_PATH, filePath);

        context.startService(intent);
    }


    @Override
    protected void onHandleIntent(Intent intent) {

        if (intent != null) {
            final String action = intent.getAction();
            if (ACTION_UPLOAD_FILE.equals(action)) {
                final String fileName = intent.getStringExtra(EXTRA_FILE_NAME);
                final String filePath = intent.getStringExtra(EXTRA_FILE_PATH);
                uploadFileReal(fileName, filePath);
            }
        }
    }

    @Override
    public void onCreate() {
        super.onCreate();

        mEventBus.register(this);
    }

    @Override
    public void onStart(@Nullable Intent intent, int startId) {
        super.onStart(intent, startId);

        NotificationHelper.createNotificationChannel(
                this,
                CHANNEL_ID,
                R.string.CHANNEL_name
        );

        startForeground(NOTIFICATION_ID, NotificationHelper.createNotification(
                this,
                CHANNEL_ID,
                getString(R.string.NOTIFICATION_title),
                getString(R.string.NOTIFICATION_text),
                android.R.drawable.stat_sys_upload
        ));
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        stopForeground(true);

        mEventBus.unregister(this);
    }

    private void uploadFileReal(String fileName, String filePath) {

        Uri file = Uri.fromFile(new File(filePath));

        String lastPathSegment = file.getLastPathSegment();

        mStorageReference.child(lastPathSegment)
                .putFile(file)
                .addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                    @Override
                    public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                        mEventBus.post(new FileUploadSuccessEvent());
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        mEventBus.post(new FileUploadErrorEvent(e.getMessage()));
                    }
                });
    }


    @Subscribe
    public void dummySubscribeMethod(DummyEvent dummyEvent) {}

    public static class DummyEvent {}
}