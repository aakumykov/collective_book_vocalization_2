package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.text.TextUtils;

import java.util.ArrayList;
import java.util.List;

public class Book {

    private List<String> mCharactersList = new ArrayList<>();

    public void addCharacter(String name) throws CharacterNameException {

        if (TextUtils.isEmpty(name))
            throw new CharacterNameIsEmptyException();

        name = name.trim();

        if (mCharactersList.contains(name))
            throw new CharacterAlreadyExistsException();

        mCharactersList.add(name);
    }



    public static class CharacterAlreadyExistsException extends CharacterNameException {
    }

    public static class CharacterNameIsEmptyException extends CharacterNameException {


    }
    public static class CharacterNameException extends Exception {


    }
}
