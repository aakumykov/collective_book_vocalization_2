package com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle;

import android.view.Menu;

import androidx.annotation.NonNull;

public class MenuCreatedEvent {

    private Menu mMenu;

    public MenuCreatedEvent(@NonNull Menu menu) {
        mMenu = menu;
    }

    public Menu getMenu() {
        return mMenu;
    }
}
