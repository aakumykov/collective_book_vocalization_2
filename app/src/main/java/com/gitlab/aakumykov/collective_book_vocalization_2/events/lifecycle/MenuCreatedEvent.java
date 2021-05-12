package com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle;

import android.view.Menu;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.iMainView;

public class MenuCreatedEvent {

    private iMainView mMainView;
    private Menu mMenu;

    public MenuCreatedEvent(@NonNull iMainView mainView, @NonNull Menu menu) {
        mMainView = mainView;
        mMenu = menu;
    }

    public iMainView getMainView() {
        return mMainView;
    }

    public Menu getMenu() {
        return mMenu;
    }
}
