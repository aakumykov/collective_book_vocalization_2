package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.eSentenceMode;

import java.util.List;

public interface iTextController {

    void unbindViews();

    void setText(List<Sentence> sentenceList);
    boolean hasText();

    void updateSentence(Sentence sentence, eSentenceMode sentenceMode);
}
