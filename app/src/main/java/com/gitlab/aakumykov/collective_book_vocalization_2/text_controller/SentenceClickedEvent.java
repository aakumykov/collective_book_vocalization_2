package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class SentenceClickedEvent extends SentenceEvent{

    public SentenceClickedEvent(Sentence sentence) {
        super(sentence);
    }
}
