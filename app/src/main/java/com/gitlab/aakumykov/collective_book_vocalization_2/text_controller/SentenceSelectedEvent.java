package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class SentenceSelectedEvent extends SentenceEvent {

    public SentenceSelectedEvent(Sentence sentence) {
        super(sentence);
    }
}
