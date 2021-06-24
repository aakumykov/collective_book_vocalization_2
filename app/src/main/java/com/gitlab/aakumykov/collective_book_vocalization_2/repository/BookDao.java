package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.annotation.NonNull;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.gitlab.aakumykov.collective_book_vocalization_2.BareBook;
import com.gitlab.aakumykov.collective_book_vocalization_2.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

@Dao
public abstract class BookDao {

    @Transaction @Insert
    public void insertBook(BareBook bareBook) {
        insertBookReal(bareBook);
        insertSentences(bareBook.getSentenceList());
    }

    @Transaction @Delete
    public abstract void deleteBook(BareBook bareBook);

    public boolean hasBook(@NonNull String bookId) {
        BareBook bareBook = getBookById(bookId);
        return (null != bareBook);
    }

    @Insert
    public abstract void insertBookReal(BareBook bareBook);

    @Insert
    public abstract void insertSentences(List<Sentence> sentenceList);

    @Query("SELECT * FROM books WHERE id = :bookId")
    public abstract BareBook getBookById(String bookId);

    @Query("SELECT * FROM books WHERE id = :bookId")
    public abstract Book getBookWithNestedObjects(String bookId);

    @Update
    public abstract void updateSentence(Sentence sentence);


    @Insert
    public abstract void insertCharacter(Hero hero);

    @Update
    public abstract void updateCharacter(Hero hero);

    @Delete
    public abstract void deleteCharacter(Hero hero);
}

