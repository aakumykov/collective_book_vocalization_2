package com.gitlab.aakumykov.collective_book_vocalization_2.new_character_dialogue.events;

import com.gitlab.aakumykov.collective_book_vocalization_2.Character;

public class AddNewCharacterSuccessEvent {

    private Character mCharacter;

    public AddNewCharacterSuccessEvent(Character character) {
        mCharacter = character;
    }

    public Character getCharacter() {
        return mCharacter;
    }
}
