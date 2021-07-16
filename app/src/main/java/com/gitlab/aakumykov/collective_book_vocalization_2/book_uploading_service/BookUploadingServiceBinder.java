package com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service;

import android.os.Binder;

import androidx.annotation.NonNull;

public class BookUploadingServiceBinder extends Binder {

    private BookUploadingService mBookUploadingService;

    public BookUploadingServiceBinder(@NonNull BookUploadingService bookUploadingService) {
        mBookUploadingService = bookUploadingService;
    }

    public BookUploadingService getBookUploadingService() {
        return mBookUploadingService;
    }
}
