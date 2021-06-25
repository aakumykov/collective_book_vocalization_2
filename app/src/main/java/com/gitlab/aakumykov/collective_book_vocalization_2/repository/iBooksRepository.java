package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.BookPOJO;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public interface iBooksRepository {

    void addBook(@NonNull BookPOJO bookPOJO);
    void removeBook(@NonNull BookPOJO bookPOJO);
    boolean hasBook(@NonNull String bookId);
    @Nullable
    BookPOJO getBook(@NonNull String bookId);

    void addHero(@NonNull Hero hero);
    void updateHero(@NonNull Hero hero);
    void removeHero(@NonNull Hero hero);

    void updateSentence(@NonNull Sentence sentence);
}
