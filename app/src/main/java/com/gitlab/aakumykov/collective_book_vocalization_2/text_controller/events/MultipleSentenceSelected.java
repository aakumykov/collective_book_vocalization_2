package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events;

import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.eSentenceMode;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.ArrayList;
import java.util.List;

public class MultipleSentenceSelected {

    private final List<Sentence> mSentenceList = new ArrayList<>();
    @Nullable private final eSentenceMode mSentenceMode;
    private final boolean mIsInSameMode;

    public MultipleSentenceSelected(List<Sentence> sentenceList, eSentenceMode sentenceMode, boolean isInSameMode) {
        mSentenceList.addAll(sentenceList);
        mSentenceMode = sentenceMode;
        mIsInSameMode = isInSameMode;
    }


}
