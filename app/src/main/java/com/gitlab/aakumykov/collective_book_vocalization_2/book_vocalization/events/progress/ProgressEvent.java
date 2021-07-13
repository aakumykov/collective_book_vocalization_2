package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events.progress;

import android.content.Context;

import androidx.annotation.NonNull;

public class ProgressEvent {

    private int mStringResourceId;

    public ProgressEvent(int stringResourceId) {
        mStringResourceId = stringResourceId;
    }

    public String getMessage(@NonNull Context context) {
        return context.getResources().getString(mStringResourceId);
    }
}
