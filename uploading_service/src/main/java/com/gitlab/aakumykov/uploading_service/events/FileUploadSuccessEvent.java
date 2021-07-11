package com.gitlab.aakumykov.uploading_service.events;

public class FileUploadSuccessEvent {

    private String mSentenceId;

    public FileUploadSuccessEvent(String sentenceId) {
        mSentenceId = sentenceId;
    }

    public String getSentenceId() {
        return mSentenceId;
    }
}
