package com.gitlab.aakumykov.collective_book_vocalization_2.htmloader;

public class HTMLoaderSuccessEvent {

    private final String mMessage;

    public HTMLoaderSuccessEvent(String message) {
        mMessage = message;
    }

    public String getMessage() {
        return mMessage;
    }
}
