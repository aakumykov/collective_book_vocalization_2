package com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.sentence;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.UploadingState;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.eUploadingState;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class SentenceUploadingError extends UploadingState {

    private final String mErrorMsg;
    private final Sentence mSentence;

    public SentenceUploadingError(@NonNull String errorMsg, @NonNull Sentence sentence) {
        mErrorMsg = errorMsg;
        mSentence = sentence;
    }

    public String getErrorMsg() {
        return mErrorMsg;
    }

    public Sentence getSentence() {
        return mSentence;
    }

    @Override
    public eUploadingState getUploadingState() {
        return eUploadingState.ERROR;
    }
}