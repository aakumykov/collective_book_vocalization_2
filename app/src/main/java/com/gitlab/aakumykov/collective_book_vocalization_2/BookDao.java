package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.NonNull;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

@Dao
public abstract class BookDao {

    @Transaction @Insert
    void insertBook(Book book) {
        insertBookReal(book);
        insertSentences(book.getSentenceList());
    }

    boolean hasBook(@NonNull String bookId) {
        Book book = getBookById(bookId);
        return (null != book);
    }

    @Insert
    abstract void insertBookReal(Book book);

    @Insert
    abstract void insertSentences(List<Sentence> sentenceList);

    @Query("SELECT * FROM books WHERE id = :id")
    abstract Book getBookById(String id);

    @Delete
    abstract void deleteBook(Book book);
}
