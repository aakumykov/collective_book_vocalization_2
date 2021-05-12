package com.gitlab.aakumykov.collective_book_vocalization_2.events.progress;

public class ErrorEvent {
    String mMessage;

    public ErrorEvent(String message) {
        mMessage = message;
    }

    public String getMessage() {
        return mMessage;
    }
}
