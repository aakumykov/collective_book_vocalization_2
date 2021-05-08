package com.gitlab.aakumykov.collective_book_vocalization_2;

public class AddNewCharacterSuccessEvent {

    private String mName;

    public AddNewCharacterSuccessEvent(String name) {
        mName = name;
    }

    public String getName() {
        return mName;
    }
}
