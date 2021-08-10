package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.annotation.NonNull;
import androidx.room.TypeConverter;

import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;

public class HeroTypeConverter {

    @TypeConverter
    public String fromHero(@NonNull Hero hero) {
        return hero.getName();
    }
}
