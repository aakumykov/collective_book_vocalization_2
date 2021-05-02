package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

public interface iTextController {
    void displayText(List<Sentence> sentenceList);
}
