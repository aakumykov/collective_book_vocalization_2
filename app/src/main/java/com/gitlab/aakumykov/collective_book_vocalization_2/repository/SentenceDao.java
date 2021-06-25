package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

@Dao
public interface SentenceDao {

    @Insert
    void insertSentence(Sentence sentence);

    @Update
    void updateSentence(Sentence sentence);

    @Query("SELECT * FROM sentences WHERE bookId = :bookId")
    List<Sentence> getSentencesOfBook(String bookId);

    @Transaction @Insert
    void insertSentenceList(List<Sentence> sentenceList);
}
