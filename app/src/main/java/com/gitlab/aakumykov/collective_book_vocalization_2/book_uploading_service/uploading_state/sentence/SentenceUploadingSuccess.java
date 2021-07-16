package com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.sentence;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.UploadingState;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.eUploadingState;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class SentenceUploadingSuccess extends UploadingState {

    private final Sentence mSentence;

    public SentenceUploadingSuccess(@NonNull Sentence sentence) {
        mSentence = sentence;
    }

    @Override
    public eUploadingState getUploadingState() {
        return eUploadingState.SUCCESS;
    }

    public Sentence getSentence() {
        return mSentence;
    }
}