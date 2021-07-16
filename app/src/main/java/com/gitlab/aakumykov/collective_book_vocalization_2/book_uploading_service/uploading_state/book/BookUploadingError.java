package com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.book;

import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.UploadingState;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.eUploadingState;

public class BookUploadingError extends UploadingState {

    private final String mErrorMsg;

    public BookUploadingError(String errorMsg) {
        mErrorMsg = errorMsg;
    }

    @Override
    public eUploadingState getUploadingState() {
        return eUploadingState.ERROR;
    }

    public String getErrorMsg() {
        return mErrorMsg;
    }
}
