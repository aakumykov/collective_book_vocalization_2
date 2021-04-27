package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.eSentenceMode;

import java.util.List;

public interface iTextController {

    interface iDisplayTextCallback {
        void onTextDisplayed();
    }

    interface iSentenceClickedCallback {
        void onSentenceClicked(Sentence sentence);
    }

    void unbindViews();

    void setText(String text);
    void setText(List<Sentence> sentenceList, iDisplayTextCallback callback);

    boolean hasText();

    void updateSentence(Sentence sentence, eSentenceMode sentenceMode);

    void onSentenceClicked(Sentence sentence);
}
