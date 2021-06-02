package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.text.TextUtils;

import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Entity(tableName = "books")
public class Book {

    private static final String TAG = Book.class.getSimpleName();

    @NonNull @PrimaryKey private String id;
    @NonNull private String name;

    @Ignore private List<Character> mCharactersList;
    @Ignore private List<Sentence> mSentenceList;


    public Book(@NonNull String id, @NonNull String name) {

        this.id = id;
        this.name = name;

        // Требуется именно такой способ создания списка-заглушки,
        // так как просто Arrays.asList() выдаёт неизменяемый список.
        mCharactersList = new ArrayList(Arrays.asList(

                new Character(UUID.randomUUID().toString(), "Автор", ColorUtils.HSLToColor(new float[]{0,0.5f,0.5f}), id),

                new Character(UUID.randomUUID().toString(), "Мишка", ColorUtils.HSLToColor(new float[]{25,0.5f,0.5f}), id),

                new Character(UUID.randomUUID().toString(), "Я", ColorUtils.HSLToColor(new float[]{55,0.5f,0.5f}), id),

                new Character(UUID.randomUUID().toString(), "Жёлтый", ColorUtils.HSLToColor(new float[]{115,0.5f,0.5f}), id),

                new Character(UUID.randomUUID().toString(), "Жёлтенький", ColorUtils.HSLToColor(new float[]{180,0.5f,0.5f}), id),

                new Character(UUID.randomUUID().toString(), "Витя", ColorUtils.HSLToColor(new float[]{220,0.5f,0.5f}), id),

                new Character(UUID.randomUUID().toString(), "Коля", ColorUtils.HSLToColor(new float[]{265,0.5f,0.5f}), id)
        ));

        mSentenceList = new ArrayList<>();
    }


    public List<Character> getCharactersList() {
        return mCharactersList;
    }

    public void addCharacter(Character character) throws CharacterNameException {

        if (TextUtils.isEmpty(character.getName()))
            throw new CharacterNameIsEmptyException();

        if (mCharactersList.contains(character))
            throw new CharacterAlreadyExistsException();

        mCharactersList.add(character);
    }

    public void setCharacterList(List<Character> characterList) {
        mCharactersList.clear();
        mCharactersList.addAll(characterList);
    }

    @NotNull
    public String getId() {
        return this.id;
    }

    @NonNull
    public String getName() {
        return name;
    }

    public void setName(@NonNull String name) {
        this.name = name;
    }

    public List<Character> getCharacterList() {
        return mCharactersList;
    }

    public List<Sentence> getSentenceList() {
        return mSentenceList;
    }


    // Классы исключений
    public static class CharacterAlreadyExistsException extends CharacterNameException { }
    public static class CharacterNameIsEmptyException extends CharacterNameException { }
    public static class CharacterNameException extends Exception { }
}
