package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.annotation.NonNull;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.gitlab.aakumykov.collective_book_vocalization_2.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.BookWithNestedObjects;
import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

@Dao
public abstract class BookDao {

    @Transaction @Insert
    public void insertBook(Book book) {
        insertBookReal(book);
        insertSentences(book.getSentenceList());
    }

    @Transaction @Delete
    public abstract void deleteBook(Book book);

    public boolean hasBook(@NonNull String bookId) {
        Book book = getBookById(bookId);
        return (null != book);
    }

    @Insert
    public abstract void insertBookReal(Book book);

    @Insert
    public abstract void insertSentences(List<Sentence> sentenceList);

    @Query("SELECT * FROM books WHERE id = :bookId")
    public abstract Book getBookById(String bookId);

    @Query("SELECT * FROM books WHERE id = :bookId")
    public abstract BookWithNestedObjects getBookWithNestedObjects(String bookId);

    @Update
    public abstract void updateSentence(Sentence sentence);


    @Insert
    public abstract void insertCharacter(Hero hero);

    @Update
    public abstract void updateCharacter(Hero hero);

    @Delete
    public abstract void deleteCharacter(Hero hero);
}

