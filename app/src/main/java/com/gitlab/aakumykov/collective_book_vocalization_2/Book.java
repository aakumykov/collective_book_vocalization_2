package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.text.TextUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Book {

    private static final String TAG = Book.class.getSimpleName();
    private List<String> mCharactersList;

    public Book() {
        // Требуется именно такой способ создания списка-заглушки,
        // так как просто Arrays.asList() выдаёт неизменяемый список.
        mCharactersList = new ArrayList(Arrays.asList(
                "Автор",
                "Бобик",
                "Барбос"
        ));
    }


    public List<String> getCharactersList() {
        return mCharactersList;
    }

    public void addCharacter(String name) throws CharacterNameException {

        if (TextUtils.isEmpty(name))
            throw new CharacterNameIsEmptyException();

        name = name.trim();

        if (mCharactersList.contains(name))
            throw new CharacterAlreadyExistsException();

        mCharactersList.add(name);
    }




    // Классы исключений
    public static class CharacterAlreadyExistsException extends CharacterNameException {
    }
    public static class CharacterNameIsEmptyException extends CharacterNameException {


    }
    public static class CharacterNameException extends Exception {


    }
}
