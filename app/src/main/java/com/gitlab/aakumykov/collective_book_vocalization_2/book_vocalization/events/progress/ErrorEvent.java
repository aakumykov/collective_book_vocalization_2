package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events.progress;

public class ErrorEvent {
    String mMessage;

    public ErrorEvent(String message) {
        mMessage = message;
    }

    public String getMessage() {
        return mMessage;
    }
}
