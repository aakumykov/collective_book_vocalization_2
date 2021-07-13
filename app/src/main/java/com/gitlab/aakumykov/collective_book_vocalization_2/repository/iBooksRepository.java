package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

public interface iBooksRepository {

    void addBook(@NonNull Book book);
    void removeBook(@NonNull Book book);
    boolean hasBook(@NonNull String bookId);
    @Nullable Book getBook(@NonNull String bookId);
    List<Book> getBooksList();

    void addHero(@NonNull Hero hero);
    void updateHero(@NonNull Hero hero);
    void removeHero(@NonNull Hero hero);

    void updateSentence(@NonNull Sentence sentence);
}
