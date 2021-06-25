package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class SentenceClickedEvent {

    private final Sentence mSentence;

    public SentenceClickedEvent(@NonNull Sentence sentence) {
        mSentence = sentence;
    }

    public Sentence getSentence() {
        return mSentence;
    }
}
