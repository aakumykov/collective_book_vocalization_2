package com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle;

import android.content.Context;
import android.view.Menu;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.iMainView;

public class MenuCreatedEvent {

    private iMainView mMainView;
    private Menu mMenu;
    private Context mAppContext;

    public MenuCreatedEvent(@NonNull iMainView mainView, @NonNull Context appContext, @NonNull Menu menu) {
        mMainView = mainView;
        mAppContext = appContext;
        mMenu = menu;
    }

    public iMainView getMainView() {
        return mMainView;
    }

    public Menu getMenu() {
        return mMenu;
    }

    public Context getAppContext() {
        return mAppContext;
    }
}
