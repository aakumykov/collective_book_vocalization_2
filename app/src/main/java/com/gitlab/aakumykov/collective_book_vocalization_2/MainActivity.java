package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.os.Bundle;
import android.view.Menu;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements iMainView {

    private MainPresenter mPresenter;
    private iTextController mTextController;
    private iToolbarController mToolbarController;
    private Menu mMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mPresenter = new MainPresenter(this);
        mTextController = new TextController();
        mToolbarController = new ToolbarController(mMenu);

        getLifecycle().addObserver(mPresenter);
    }

    public iTextController getTextController() {
        return mTextController;
    }

    public iToolbarController getToolbarController() {
        return mToolbarController;
    }
}