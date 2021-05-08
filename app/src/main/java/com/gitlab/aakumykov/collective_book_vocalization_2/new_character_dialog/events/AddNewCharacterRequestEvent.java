package com.gitlab.aakumykov.collective_book_vocalization_2.new_character_dialog.events;

public class AddNewCharacterRequestEvent {

    private String mName;

    public AddNewCharacterRequestEvent(String name) {
        mName = name;
    }

    public String getName() {
        return mName;
    }
}
