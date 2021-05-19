package com.gitlab.aakumykov.collective_book_vocalization_2.file_player.events;

public class FilePlayerErrorEvent {

    private final String mErrorMsg;

    public FilePlayerErrorEvent(String errorMsg) {
        mErrorMsg = errorMsg;
    }

    public String getErrorMsg() {
        return mErrorMsg;
    }
}
