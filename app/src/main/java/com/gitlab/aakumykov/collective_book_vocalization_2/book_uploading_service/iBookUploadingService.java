package com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;

import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.UploadingState;

public interface iBookUploadingService {

    LiveData<UploadingState> getUploadingStateLiveData();

    void uploadBook(@NonNull Book book);

}
