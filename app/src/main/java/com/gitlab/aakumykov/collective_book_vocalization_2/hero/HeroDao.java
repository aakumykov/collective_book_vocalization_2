package com.gitlab.aakumykov.collective_book_vocalization_2.hero;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Update;

@Dao
public interface HeroDao {

    @Insert
    void insertHero(Hero hero);

    @Update
    void updateHero(Hero hero);

    @Delete
    void deleteHero(Hero hero);
}
