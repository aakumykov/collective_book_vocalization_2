package com.gitlab.aakumykov.audio_recorder.recording_events;

public class RecordErrorEvent {

    private final String mErrorMsg;

    public RecordErrorEvent(String errorMsg) {
        mErrorMsg = errorMsg;
    }

    public String getErrorMsg() {
        return mErrorMsg;
    }
}
