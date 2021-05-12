package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events;

import com.gitlab.aakumykov.collective_book_vocalization_2.eSentenceMode;

import javax.annotation.Nullable;

public abstract class SentenceSelectionEvent {

    @Nullable
    private final eSentenceMode mSentenceMode;

    public SentenceSelectionEvent(@Nullable eSentenceMode sentenceMode) {
        mSentenceMode = sentenceMode;
    }

    @Nullable
    public eSentenceMode getSentenceMode() {
        return mSentenceMode;
    }
}
