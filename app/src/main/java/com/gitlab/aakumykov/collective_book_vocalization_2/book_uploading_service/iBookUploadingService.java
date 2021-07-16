package com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;

public interface iBookUploadingService {

    void uploadBook(@NonNull Book book);

}
