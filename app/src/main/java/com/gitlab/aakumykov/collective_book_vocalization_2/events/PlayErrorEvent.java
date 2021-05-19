package com.gitlab.aakumykov.collective_book_vocalization_2.events;

public class PlayErrorEvent {

    private String mErrorMsg;

    public PlayErrorEvent(String errorMsg) {
        mErrorMsg = errorMsg;
    }

    public String getErrorMsg() {
        return mErrorMsg;
    }
}
