package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller;

import com.gitlab.aakumykov.collective_book_vocalization_2.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.eSentenceMode;

import java.util.List;

public interface iTextController {

    interface SetTextCallback {
        void onTextDisplayed();
    }

    void setText(String text);
    void setText(List<Sentence> sentenceList, iTextController.SetTextCallback callback);

    boolean hasText();

    void updateSentence(Sentence sentence, eSentenceMode sentenceMode);
    void onSentenceClicked(Sentence sentence);
}
