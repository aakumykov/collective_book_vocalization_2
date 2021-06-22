package com.gitlab.aakumykov.audio_recorder;

public interface iVocalizationDialogCallbacks {

    void onAudioRecordComplete();
    void onAudioRecordCancelled();
    void onAudioRecordError(String errorMessage);
}
