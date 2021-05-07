package com.gitlab.aakumykov.collective_book_vocalization_2;

public class AddNewCharacterErrorEvent {

    private String mErrorMsg;

    public AddNewCharacterErrorEvent(String errorMsg) {
        mErrorMsg = errorMsg;
    }

    public String getErrorMsg() {
        return mErrorMsg;
    }
}
