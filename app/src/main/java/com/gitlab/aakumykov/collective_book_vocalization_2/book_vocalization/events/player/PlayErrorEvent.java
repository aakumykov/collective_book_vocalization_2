package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events.player;

public class PlayErrorEvent {

    private final String mErrorMsg;

    public PlayErrorEvent(String errorMsg) {
        mErrorMsg = errorMsg;
    }

    public String getErrorMsg() {
        return mErrorMsg;
    }
}
