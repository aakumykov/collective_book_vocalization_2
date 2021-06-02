package com.gitlab.aakumykov.collective_book_vocalization_2.books_repository;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.BookWithNestedObjects;
import com.gitlab.aakumykov.collective_book_vocalization_2.Character;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;


public interface iBooksRepository {

    List<Book> listBooks();

    @Nullable Book getBook(@NonNull String bookId);


    void addBook(@NonNull Book book);

    void updateBook(@NonNull Book book);

    void removeBook(@NonNull Book book);

    boolean hasBook(String bookId);


    void addSentence(@NonNull Sentence sentence);

    void addCharacter(@NonNull Character character);


    BookWithNestedObjects getComplexBook(@NonNull String bookId);
}
