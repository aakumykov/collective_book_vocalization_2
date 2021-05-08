package com.gitlab.aakumykov.collective_book_vocalization_2.new_character_dialog.events;

public class AddNewCharacterSuccessEvent {

    private String mName;

    public AddNewCharacterSuccessEvent(String name) {
        mName = name;
    }

    public String getName() {
        return mName;
    }
}
