package com.gitlab.aakumykov.collective_book_vocalization_2.events;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.SentencePOJO;

import java.util.List;

public class TextLoadedEvent {

    private final List<SentencePOJO> mSentencePOJOList;

    public TextLoadedEvent(List<SentencePOJO> sentencePOJOList) {
        mSentencePOJOList = sentencePOJOList;
    }

    public List<SentencePOJO> getSentenceList() {
        return mSentencePOJOList;
    }
}
