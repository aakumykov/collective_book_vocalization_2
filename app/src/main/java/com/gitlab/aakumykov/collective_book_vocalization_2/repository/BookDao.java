package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.annotation.NonNull;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.BookPOJO;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

@Dao
public abstract class BookDao {

    @Transaction @Insert
    public void insertBook(BookPOJO bookPOJO) {
        insertBookReal(bookPOJO);
        insertSentences(bookPOJO.getSentenceList());
    }

    @Transaction @Delete
    public abstract void deleteBook(BookPOJO bookPOJO);

    public boolean hasBook(@NonNull String bookId) {
        BookPOJO bookPOJO = getBookById(bookId);
        return (null != bookPOJO);
    }

    @Insert
    public abstract void insertBookReal(BookPOJO bookPOJO);

    @Insert
    public abstract void insertSentences(List<Sentence> sentenceList);

    @Query("SELECT * FROM books WHERE id = :bookId")
    public abstract BookPOJO getBookById(String bookId);

    @Query("SELECT * FROM books WHERE id = :bookId")
    public abstract Book getBookRelation(String bookId);


    @Update @Transaction
    public abstract void updateSentence(Sentence sentence);


    @Insert
    public abstract void insertCharacter(Hero hero);

    @Update
    public abstract void updateCharacter(Hero hero);

    @Delete
    public abstract void deleteCharacter(Hero hero);
}

