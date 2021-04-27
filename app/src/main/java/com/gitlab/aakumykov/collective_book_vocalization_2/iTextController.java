package com.gitlab.aakumykov.collective_book_vocalization_2;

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
