package com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service;

import android.os.Binder;

import androidx.annotation.NonNull;

public class BookUploadingServiceBinder extends Binder {

    private iBookUploadingService mBookUploadingService;

    public BookUploadingServiceBinder(@NonNull iBookUploadingService bookUploadingService) {
        mBookUploadingService = bookUploadingService;
    }

    public iBookUploadingService getBookUploadingService() {
        return mBookUploadingService;
    }
}
