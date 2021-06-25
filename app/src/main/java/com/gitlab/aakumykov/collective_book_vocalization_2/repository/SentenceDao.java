package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.SentencePOJO;

import java.util.List;

@Dao
public interface SentenceDao {

    @Insert
    void insertSentence(SentencePOJO sentencePOJO);

    @Update
    void updateSentence(SentencePOJO sentencePOJO);

    @Query("SELECT * FROM sentences WHERE bookId = :bookId")
    List<SentencePOJO> getSentencesOfBook(String bookId);

    @Transaction @Insert
    void insertSentenceList(List<SentencePOJO> sentencePOJOList);
}
