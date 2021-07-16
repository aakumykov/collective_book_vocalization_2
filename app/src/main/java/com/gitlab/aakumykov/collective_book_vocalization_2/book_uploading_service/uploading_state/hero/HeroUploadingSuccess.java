package com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.hero;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.UploadingState;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.eUploadingState;
import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;

public class HeroUploadingSuccess extends UploadingState {

    private final Hero mHero;

    public HeroUploadingSuccess(@NonNull Hero sentence) {
        mHero = sentence;
    }

    @Override
    public eUploadingState getUploadingState() {
        return eUploadingState.SUCCESS;
    }

    public Hero getHero() {
        return mHero;
    }
}