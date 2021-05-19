package com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle;

import android.content.Context;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.iMainView;

public class ActivityStartedEvent {

    @NonNull private iMainView mMainView;
    @NonNull private Context mContext;

    public ActivityStartedEvent(@NonNull iMainView mainView, @NonNull Context context) {
        mMainView = mainView;
        mContext = context;
    }

    @NonNull
    public iMainView getMainView() {
        return mMainView;
    }

    @NonNull
    public Context getContext() {
        return mContext;
    }
}
