package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

public class TextChangedEvent {

    private List<Sentence> mSentenceList;

    public TextChangedEvent(List<Sentence> sentenceList) {
        mSentenceList = sentenceList;
    }

    public List<Sentence> getSentenceList() {
        return mSentenceList;
    }
}
