package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events;

import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.eSentenceMode;

import org.jetbrains.annotations.Nullable;

public class OneSentenceSelectionEvent extends SentenceSelectionEvent {

    public OneSentenceSelectionEvent(@Nullable eSentenceMode sentenceMode) {
        super(sentenceMode);
    }

}
