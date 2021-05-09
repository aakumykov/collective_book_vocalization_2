package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.StringRes;

public class ToastEvent {

    private final int mMessageId;

    public ToastEvent(@StringRes int stringResourceId) {
        mMessageId = stringResourceId;
    }

    @StringRes
    public int getMessageId() {
        return mMessageId;
    }
}
