package com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle;

import com.gitlab.aakumykov.collective_book_vocalization_2.iMainView;

public class ActivityStartedEvent {

    private iMainView mMainView;

    public ActivityStartedEvent(iMainView mainView) {
        mMainView = mainView;
    }

    public iMainView getMainView() {
        return mMainView;
    }
}
