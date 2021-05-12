package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.text.TextUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Book {

    private static final String TAG = Book.class.getSimpleName();
    private List<Character> mCharactersList;

    public Book() {
        // Требуется именно такой способ создания списка-заглушки,
        // так как просто Arrays.asList() выдаёт неизменяемый список.
        mCharactersList = new ArrayList(Arrays.asList(
//                new Character("Автор"),
//                new Character("Бобик"),
//                new Character("Барбос")
        ));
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
    public static class CharacterAlreadyExistsException extends CharacterNameException {
    }
    public static class CharacterNameIsEmptyException extends CharacterNameException {


    }
    public static class CharacterNameException extends Exception {


    }
}
