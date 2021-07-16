package com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.hero;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.UploadingState;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.eUploadingState;
import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;

public class HeroUploadingError extends UploadingState {

    private final String mErrorMsg;
    private final Hero mHero;

    public HeroUploadingError(@NonNull String errorMsg, @NonNull Hero sentence) {
        mErrorMsg = errorMsg;
        mHero = sentence;
    }

    public String getErrorMsg() {
        return mErrorMsg;
    }

    public Hero getHero() {
        return mHero;
    }

    @Override
    public eUploadingState getUploadingState() {
        return eUploadingState.ERROR;
    }
}