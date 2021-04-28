package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events;

import com.gitlab.aakumykov.collective_book_vocalization_2.eSentenceMode;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class OneSentenceSelected {

    private Sentence mSentence;

    public OneSentenceSelected(Sentence sentence) {
        mSentence = sentence;
    }

    public eSentenceMode getMode() {
        return mSentence.getMode();
    }
}
