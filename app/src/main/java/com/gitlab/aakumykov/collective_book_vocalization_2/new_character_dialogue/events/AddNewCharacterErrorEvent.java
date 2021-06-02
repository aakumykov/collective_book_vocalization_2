package com.gitlab.aakumykov.collective_book_vocalization_2.new_character_dialogue.events;

public class AddNewCharacterErrorEvent {

    private String mErrorMsg;

    public AddNewCharacterErrorEvent(String errorMsg) {
        mErrorMsg = errorMsg;
    }

    public String getErrorMsg() {
        return mErrorMsg;
    }
}
