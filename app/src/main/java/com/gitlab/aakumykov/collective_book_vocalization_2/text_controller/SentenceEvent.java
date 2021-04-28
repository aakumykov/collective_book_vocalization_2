package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public abstract class SentenceEvent {

    private Sentence mSentence;

    public SentenceEvent(Sentence sentence) {
        mSentence = sentence;
    }

    public Sentence getSentence() {
        return mSentence;
    }
}
