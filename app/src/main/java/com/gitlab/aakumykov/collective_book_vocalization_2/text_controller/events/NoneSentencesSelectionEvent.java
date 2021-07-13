package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events;

import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.eSentenceMode;

public class NoneSentencesSelectionEvent extends SentenceSelectionEvent {

    public NoneSentencesSelectionEvent() {
        super(eSentenceMode.DUMMY_MODE);
    }
}
