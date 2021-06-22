package com.gitlab.aakumykov.audio_recorder.recording_events;

public class AudioRecordCompleteEvent {

    private final String mFileName;

    public AudioRecordCompleteEvent(String fileName) {
        mFileName = fileName;
    }

    public String getFileName() {
        return mFileName;
    }
}
