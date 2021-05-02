package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

public class TextLoadedEvent {

    private final List<Sentence> mSentenceList;

    public TextLoadedEvent(List<Sentence> sentenceList) {
        mSentenceList = sentenceList;
    }

    public List<Sentence> getSentenceList() {
        return mSentenceList;
    }
}
