package com.gitlab.aakumykov.uploading_service.events;

public class FileUploadErrorEvent {

    private final String mSentenceId;
    private final String mErrorMsg;

    public FileUploadErrorEvent(String sentenceId, String errorMsg) {
        mSentenceId = sentenceId;
        mErrorMsg = errorMsg;
    }

    public String getSentenceId() {
        return mSentenceId;
    }

    public String getErrorMsg() {
        return mErrorMsg;
    }
}
