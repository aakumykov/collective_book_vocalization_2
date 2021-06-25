package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;

import java.util.List;

@Dao
public interface HeroDao {

    @Insert
    void insertHero(Hero hero);

    @Update
    void updateHero(Hero hero);

    @Delete
    void deleteHero(Hero hero);

    @Query("SELECT * FROM heroes WHERE sentenceId = :sentenceId")
    List<Hero> getHeroesForSentence(String sentenceId);
}
