package com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller;

import android.view.Menu;

public class ToolbarController implements iToolbarController {

    private Menu mMenu;

    public ToolbarController(Menu menu) {
        mMenu = menu;
    }


    @Override
    public void unbindViews() {
        mMenu = null;
    }
}
