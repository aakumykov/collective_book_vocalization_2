package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.BareBook;
import com.gitlab.aakumykov.collective_book_vocalization_2.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public interface iBooksRepository {

    void addBook(@NonNull BareBook bareBook);
    void removeBook(@NonNull BareBook bareBook);
    boolean hasBook(@NonNull String bookId);

    void addHero(@NonNull Hero hero);
    void updateHero(@NonNull Hero hero);
    void removeHero(@NonNull Hero hero);

    @Nullable
    Book getBookWithNestedObjects(@NonNull String bookId);

    void updateSentence(@NonNull Sentence sentence);

}
