package com.gitlab.aakumykov.collective_book_vocalization_2.books_repository.room.dao;

import androidx.annotation.NonNull;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;


@Dao
public abstract class SentenceDao {

    @Insert
    public abstract void insertSentence(Sentence sentence);

    @Insert
    abstract void insertSentenceList(List<Sentence> sentenceList);

    @Update
    abstract void updateSentence(Sentence sentence);

    @Delete
    abstract void deleteSentence(Sentence sentence);

    @Query("SELECT * FROM sentences WHERE id = :id")
    abstract Sentence getSentenceById(@NonNull String id);

    @Query("SELECT * FROM sentences WHERE bookId = :bookId")
    abstract List<Sentence> getSentenceList(@NonNull String bookId);


    boolean hasSentence(Sentence sentence) {
        Sentence existingSentence = getSentenceById(sentence.getId());
        return (null != existingSentence);
    }
}
