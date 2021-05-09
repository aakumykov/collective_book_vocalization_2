package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.NonNull;

public class ToastEvent {

    private final String mText;

    public ToastEvent(@NonNull String text) {
        mText = text;
    }

    public String getText() {
        return mText;
    }
}
