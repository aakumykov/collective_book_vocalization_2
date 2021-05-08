package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events;

import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.eSentenceMode;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.ArrayList;
import java.util.List;

public class MultipleSentenceSelectedEvent extends SentenceSelectedEvent {

    private final List<Sentence> mSentenceList = new ArrayList<>();
    @Nullable private final eSentenceMode mSentenceMode;
    private final boolean mIsSimilarMode;

    public MultipleSentenceSelectedEvent(List<Sentence> sentenceList,
                                         @Nullable eSentenceMode sentenceMode,
                                         boolean isSimilarMode)
    {
        mSentenceList.addAll(sentenceList);
        mSentenceMode = sentenceMode;
        mIsSimilarMode = isSimilarMode;
    }

    @Nullable
    public eSentenceMode getSentenceMode() {
        return mSentenceMode;
    }

    public boolean isSimilarMode() {
        return mIsSimilarMode;
    }
}
