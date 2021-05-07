package com.gitlab.aakumykov.collective_book_vocalization_2;

public class AddNewCharacterRequestEvent {

    private String mName;

    public AddNewCharacterRequestEvent(String name) {
        mName = name;
    }

    public String getName() {
        return mName;
    }
}
