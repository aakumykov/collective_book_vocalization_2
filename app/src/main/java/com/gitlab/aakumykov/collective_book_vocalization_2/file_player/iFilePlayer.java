package com.gitlab.aakumykov.collective_book_vocalization_2.file_player;

import androidx.annotation.NonNull;

public interface iFilePlayer {

    interface Callbacks {
        void onPlayError(@NonNull String errorMsg);
        void onPlayComplete();
    }

    void play(@NonNull String filePath, @NonNull Callbacks callbacks);
    void pause();
    void resume();
    void stop();
}
