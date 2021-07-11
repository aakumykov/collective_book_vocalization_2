package com.gitlab.aakumykov.uploading_service;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gitlab.aakumykov.helpers_module.NotificationHelper;
import com.gitlab.aakumykov.uploading_service.events.FileUploadErrorEvent;
import com.gitlab.aakumykov.uploading_service.events.FileUploadSuccessEvent;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

import java.io.File;

public class UploadingService extends IntentService {

    private static final String REMOTE_UPLOADING_DIR = "book_vocalization";

    private static final String TAG = UploadingService.class.getSimpleName();

    private static final String ACTION_UPLOAD_FILE = "com.gitlab.aakumykov.uploading_service.action.UPLOAD_FILE";
    private static final String EXTRA_SENTENCE_ID = "com.gitlab.aakumykov.uploading_service.extra.SENTENCE_ID";
    private static final String EXTRA_FILE_PATH = "com.gitlab.aakumykov.uploading_service.extra.FILE_PATH";

    public static final String CHANNEL_ID = "uploading_notifications";

    private static final int FOREGROUND_NOTIFICATION_ID = 2;//View.generateViewId();

    private final StorageReference mStorageReference = FirebaseStorage.getInstance().getReference(REMOTE_UPLOADING_DIR);

    private final EventBus mEventBus = EventBus.getDefault();


    public UploadingService() {
        super(UploadingService.class.getSimpleName());
    }


    public static void startUploadingFile(@NonNull Context context, @NonNull String sentenceId, @NonNull String filePath) {

        Intent intent = new Intent(context, UploadingService.class);

        intent.setAction(ACTION_UPLOAD_FILE);
        intent.putExtra(EXTRA_SENTENCE_ID, sentenceId);
        intent.putExtra(EXTRA_FILE_PATH, filePath);

        context.startService(intent);
    }


    @Override
    protected void onHandleIntent(Intent intent) {
        if (intent != null) {

            final String action = intent.getAction();

            if (ACTION_UPLOAD_FILE.equals(action)) {
                uploadFileReal(
                        intent.getStringExtra(EXTRA_SENTENCE_ID),
                        intent.getStringExtra(EXTRA_FILE_PATH)
                );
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

        startForeground(
                FOREGROUND_NOTIFICATION_ID,
                NotificationHelper.createNotification(
                    this,
                    CHANNEL_ID,
                    getString(R.string.NOTIFICATION_title),
                    getString(R.string.NOTIFICATION_text),
                    android.R.drawable.stat_sys_upload
                )
        );
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        stopForeground(true);

        mEventBus.unregister(this);
    }


    private void uploadFileReal(String sentenceId, String filePath) {

        if (null == sentenceId)
            throw new IllegalArgumentException("sentenceId argument cannot be null");

        filePath = filePath.trim();
        if (TextUtils.isEmpty(filePath))
            throw new IllegalArgumentException("filePath cannot be empty");


        Uri file = Uri.fromFile(new File(filePath));

        String fileName = file.getLastPathSegment();

        mStorageReference
                .child(fileName)
                .putFile(file)
                .addOnSuccessListener(
                        taskSnapshot -> mEventBus.post(
                                new FileUploadSuccessEvent(sentenceId)
                        )
                )
                .addOnFailureListener(
                        e -> mEventBus.post(
                                new FileUploadErrorEvent(sentenceId, e.getMessage())
                        )
                );
    }


    /**
     * Этот объект только посылает события, но EventBus требует, чтобы был ещё и приёмник. Пустой
     * метод ниже он и есть.
     * @param dummyEvent Пустое событие для пустого приёмника.
     */
    @Subscribe
    public void dummySubscribeMethod(DummyEvent dummyEvent) {}

    public static class DummyEvent {}
}