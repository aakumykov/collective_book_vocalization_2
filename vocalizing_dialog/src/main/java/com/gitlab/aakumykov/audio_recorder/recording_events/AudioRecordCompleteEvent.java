package com.gitlab.aakumykov.audio_recorder.recording_events;

public class AudioRecordCompleteEvent {

    private final String mFilePath;

    public AudioRecordCompleteEvent(String filePath) {
        mFilePath = filePath;
    }

    public String getFilePath() {
        return mFilePath;
    }
}
