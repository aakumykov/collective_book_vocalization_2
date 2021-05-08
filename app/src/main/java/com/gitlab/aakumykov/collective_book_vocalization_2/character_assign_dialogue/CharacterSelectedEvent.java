package com.gitlab.aakumykov.collective_book_vocalization_2.character_assign_dialogue;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.Character;

public class CharacterSelectedEvent {

    private Character mCharacter;

    public CharacterSelectedEvent(@NonNull Character character) {
        mCharacter = character;
    }

    public Character getCharacter() {
        return mCharacter;
    }
}
