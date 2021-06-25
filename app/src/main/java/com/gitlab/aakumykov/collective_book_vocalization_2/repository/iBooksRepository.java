package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.SentencePOJO;

public interface iBooksRepository {

    void addBook(@NonNull Book book);
    void removeBook(@NonNull Book book);
    boolean hasBook(@NonNull String bookId);
    @Nullable Book getBook(@NonNull String bookId);

    void addHero(@NonNull Hero hero);
    void updateHero(@NonNull Hero hero);
    void removeHero(@NonNull Hero hero);

    void updateSentence(@NonNull SentencePOJO sentencePOJO);
}
