package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.BookWithNestedObjects;
import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public interface iBooksRepository {

    void addBook(@NonNull Book book);
    void removeBook(@NonNull Book book);
    boolean hasBook(@NonNull String bookId);

    void addCharacter(@NonNull Hero hero);
    void updateCharacter(@NonNull Hero hero);
    void removeCharacter(@NonNull Hero hero);

    @Nullable
    BookWithNestedObjects getBookWithNestedObjects(@NonNull String bookId);

    void updateSentence(@NonNull Sentence sentence);

}
