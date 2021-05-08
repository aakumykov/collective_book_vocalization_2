package com.gitlab.aakumykov.collective_book_vocalization_2.new_character_dialog.events;

import com.gitlab.aakumykov.collective_book_vocalization_2.Character;

public class AddNewCharacterSuccessEvent {

    private Character mName;

    public AddNewCharacterSuccessEvent(Character name) {
        mName = name;
    }

    public Character getName() {
        return mName;
    }
}
