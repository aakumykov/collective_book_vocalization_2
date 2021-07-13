package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.content.Context;
import android.content.Intent;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.firestore_uploading_service.FileUploadingService;
import com.gitlab.aakumykov.firestore_uploading_service.FileUploadingTask;
import com.gitlab.aakumykov.firestore_uploading_service.events.FileUploadingErrorEvent;
import com.gitlab.aakumykov.firestore_uploading_service.events.FileUploadingSuccessEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

public class FileUploader {

    public interface Callbacks {
        void onFileUploadingSuccess(@NonNull FileUploadingTask fileUploadingTask);
        void onFileUploadingError(@NonNull FileUploadingTask fileUploadingTask, @NonNull String errorMsg);
    }

    @NonNull private final Context mAppContext;
    @NonNull private final Callbacks mCallbacks;

    @NonNull private final EventBus mEventBus = EventBus.getDefault();

    private FileUploadingTask mFileUploadingTask;


    public FileUploader(@NonNull Context appContext, Callbacks callbacks) {
        mAppContext = appContext;
        mCallbacks = callbacks;

        mEventBus.register(this);
    }

    public void upload(@NonNull FileUploadingTask fileUploadingTask) {

        mFileUploadingTask = fileUploadingTask;

        Intent intent = new Intent(mAppContext, FileUploadingService.class);
        intent.putExtra(FileUploadingService.EXTRA_FILE_UPLOADING_TASK, fileUploadingTask);

        mAppContext.startService(intent);
    }

    @Subscribe
    public void onFileUploadingSuccessEvent(FileUploadingSuccessEvent fileUploadingSuccessEvent) {
        mCallbacks.onFileUploadingSuccess(mFileUploadingTask);
    }

    @Subscribe
    public void onFileUploadingErrorEvent(FileUploadingErrorEvent fileUploadingErrorEvent) {
        mCallbacks.onFileUploadingError(mFileUploadingTask, fileUploadingErrorEvent.getErrorMsg());
    }
}
