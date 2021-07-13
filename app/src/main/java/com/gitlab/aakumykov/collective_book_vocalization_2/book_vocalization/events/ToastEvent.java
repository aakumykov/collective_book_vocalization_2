package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.annotation.StringRes;

public class ToastEvent {

    @NonNull
    private final String mText;

    public ToastEvent(@NonNull String text) {
        mText = text;
    }

    public ToastEvent(@NonNull Context context, @StringRes int stringResourceId) {
        mText = context.getResources().getString(stringResourceId);
    }

    @NonNull
    public String getText() {
        return mText;
    }
}
