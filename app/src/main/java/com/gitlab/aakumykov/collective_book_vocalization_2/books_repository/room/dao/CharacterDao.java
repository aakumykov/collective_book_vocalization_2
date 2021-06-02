package com.gitlab.aakumykov.collective_book_vocalization_2.books_repository.room.dao;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.gitlab.aakumykov.collective_book_vocalization_2.Character;

import java.util.List;

@Dao
public abstract class CharacterDao {

    @Insert
    public abstract void insertCharacter(Character character);

    @Insert
    abstract void insertCharacterList(List<Character> characterList);

    @Update
    abstract void updateCharacter(Character character);

    @Update
    abstract void updateCharacters(List<Character> characterList);

    @Delete
    abstract void deleteCharacter(Character character);

    @Nullable
    @Query("SELECT * FROM characters WHERE id = :id")
    abstract Character getCharacterById(String id);

    boolean hasCharacter(@NonNull Character character) {
        Character existingCharacter = getCharacterById(character.getId());
        return (null != existingCharacter);
    }

    @Query("SELECT * FROM characters WHERE bookId = :bookId")
    public abstract List<Character> getCharacterList(String bookId);
}
