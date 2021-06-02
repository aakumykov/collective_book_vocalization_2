package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Transaction;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

@Dao
public abstract class BookDao {

    @Transaction
    @Insert
    void insertBook(Book book) {
        insertBookReal(book);
        insertSentences(book.getSentenceList());
    }

    @Insert
    abstract void insertBookReal(Book book);

    @Insert
    abstract void insertSentences(List<Sentence> sentenceList);
}
