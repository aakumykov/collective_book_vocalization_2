package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.text.TextUtils;

import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import androidx.room.Ignore;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Book {

    @NonNull
    private final String id;

    @Ignore
    private List<Character> mCharactersList;


    public Book(@NonNull String id) {

        this.id = id;

        // Требуется именно такой способ создания списка-заглушки,
        // так как просто Arrays.asList() выдаёт неизменяемый список.
        mCharactersList = new ArrayList(Arrays.asList(
                new Character("Автор", ColorUtils.HSLToColor(new float[]{0,0.5f,0.5f})),
                new Character("Мишка", ColorUtils.HSLToColor(new float[]{25,0.5f,0.5f})),
                new Character("Я", ColorUtils.HSLToColor(new float[]{55,0.5f,0.5f})),
                new Character("Жёлтый", ColorUtils.HSLToColor(new float[]{115,0.5f,0.5f})),
                new Character("Жёлтенький", ColorUtils.HSLToColor(new float[]{180,0.5f,0.5f})),
                new Character("Витя", ColorUtils.HSLToColor(new float[]{220,0.5f,0.5f})),
                new Character("Коля", ColorUtils.HSLToColor(new float[]{265,0.5f,0.5f}))
        ));
    }


    @NonNull
    public String getId() {
        return id;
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


    // Классы исключений
    public static class CharacterAlreadyExistsException extends CharacterNameException { }
    public static class CharacterNameIsEmptyException extends CharacterNameException { }
    public static class CharacterNameException extends Exception { }
}
