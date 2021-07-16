package com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.book;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.UploadingState;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.eUploadingState;

public class BookUploadingSuccess extends UploadingState {

    private final Book mBook;

    public BookUploadingSuccess(@NonNull Book book) {
        mBook = book;
    }

    @Override
    public eUploadingState getUploadingState() {
        return eUploadingState.SUCCESS;
    }

    public Book getBook() {
        return mBook;
    }
}
