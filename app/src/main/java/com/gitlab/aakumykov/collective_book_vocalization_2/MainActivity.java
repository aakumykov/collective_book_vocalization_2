package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.os.Bundle;
import android.view.Menu;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private MainPresenter mPresenter;
    private iTextController mTextController;
    private iToolbarController mToolbarController;
    private Menu mMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mPresenter = new MainPresenter();
        mTextController = new TextController();
        mToolbarController = new ToolbarController(mMenu);
    }

    @Override
    protected void onStart() {
        super.onStart();
        mPresenter.bindViews(mTextController, mToolbarController);
    }

    @Override
    protected void onStop() {
        super.onStop();
        mPresenter.unbindViews();
    }
}