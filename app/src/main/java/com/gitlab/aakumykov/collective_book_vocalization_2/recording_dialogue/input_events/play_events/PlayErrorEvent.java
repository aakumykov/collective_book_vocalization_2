package com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.input_events.play_events;

public class PlayErrorEvent {

    private final String mErrorMsg;

    public PlayErrorEvent(String errorMsg) {
        mErrorMsg = errorMsg;
    }

    public String getErrorMsg() {
        return mErrorMsg;
    }
}
