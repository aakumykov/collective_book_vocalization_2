package com.gitlab.aakumykov.collective_book_vocalization_2;

public enum eRecorderState {
    HIDDEN,
    INITIAL,

    RECODING,
    RECORDING_PAUSED,
    RECORDING_DONE,

    PLAYING,
    PLAYING_PAUSED,
    PLAYING_STOPPED,
    PLAYING_ERROR
}
