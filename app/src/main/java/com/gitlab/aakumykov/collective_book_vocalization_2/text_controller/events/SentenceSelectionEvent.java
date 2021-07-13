package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.eSentenceMode;

public abstract class SentenceSelectionEvent {

    @NonNull
    private final eSentenceMode mSentenceMode;

    public SentenceSelectionEvent(@NonNull eSentenceMode sentenceMode) {
        mSentenceMode = sentenceMode;
    }

    @NonNull
    public eSentenceMode getSentenceMode() {
        return mSentenceMode;
    }
}
