package com.gitlab.aakumykov.collective_book_vocalization_2.new_character_dialogue.events;

import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;

public class AddNewCharacterRequestEvent {

    private Hero mName;

    public AddNewCharacterRequestEvent(Hero name) {
        mName = name;
    }

    public Hero getName() {
        return mName;
    }
}
