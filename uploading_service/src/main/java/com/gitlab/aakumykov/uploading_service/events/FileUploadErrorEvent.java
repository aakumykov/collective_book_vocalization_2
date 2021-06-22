package com.gitlab.aakumykov.uploading_service.events;

public class FileUploadErrorEvent {

    private final String mErrorMsg;

    public FileUploadErrorEvent(String errorMsg) {
        mErrorMsg = errorMsg;
    }

    public String getErrorMsg() {
        return mErrorMsg;
    }
}
