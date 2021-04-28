package com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller;

import android.view.Menu;

public class ToolbarController implements iToolbarController {

    private Menu mMenu;

    public ToolbarController() {

    }

    @Override
    public void bindMenu(Menu menu) {
        mMenu = menu;
    }

    @Override
    public void unbindViews() {
        mMenu = null;
    }
}
