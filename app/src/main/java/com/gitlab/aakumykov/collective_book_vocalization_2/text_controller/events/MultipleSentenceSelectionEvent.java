package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.eSentenceMode;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.ArrayList;
import java.util.List;

public class MultipleSentenceSelectionEvent extends SentenceSelectionEvent {

    private final List<Sentence> mSentenceList = new ArrayList<>();

    public MultipleSentenceSelectionEvent(@NonNull eSentenceMode sentenceMode)
    {
        super(sentenceMode);
    }
}
