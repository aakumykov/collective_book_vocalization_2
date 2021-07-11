package com.gitlab.aakumykov.collective_book_vocalization_2.sentence;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

@Dao
public abstract class SentenceDao {

    @Update
    public abstract void updateSentencePOJO(SentencePOJO sentencePOJO);


    @Query("SELECT * FROM sentences WHERE bookId = :bookId")
    abstract List<Sentence> getSentencesOfBook(String bookId);


    public void insertSentenceList(List<Sentence> sentenceList) {
        insertSentencePOJOList(
                sentenceList.stream().map(
                        (Function<Sentence, SentencePOJO>) sentence -> sentence
                ).collect(Collectors.toList())
        );
    }

    @Transaction @Insert
    abstract void insertSentencePOJOList(List<SentencePOJO> sentencePOJOList);
}
