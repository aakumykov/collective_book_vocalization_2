package com.gitlab.aakumykov.collective_book_vocalization_2.new_character_dialogue.events;

import com.gitlab.aakumykov.collective_book_vocalization_2.Character;

public class AddNewCharacterRequestEvent {

    private Character mName;

    public AddNewCharacterRequestEvent(Character name) {
        mName = name;
    }

    public Character getName() {
        return mName;
    }
}
