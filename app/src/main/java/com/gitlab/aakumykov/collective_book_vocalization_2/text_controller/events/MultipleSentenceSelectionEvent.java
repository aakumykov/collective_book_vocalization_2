package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events;

import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.eSentenceMode;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.ArrayList;
import java.util.List;

public class MultipleSentenceSelectionEvent extends SentenceSelectionEvent {

    private final List<Sentence> mSentenceList = new ArrayList<>();
    private final boolean mIsSimilarMode;

    public MultipleSentenceSelectionEvent(@Nullable eSentenceMode sentenceMode, boolean isSimilarMode)
    {
        super(sentenceMode);
        mIsSimilarMode = isSimilarMode;
    }

    public boolean isSimilarMode() {
        return mIsSimilarMode;
    }
}
