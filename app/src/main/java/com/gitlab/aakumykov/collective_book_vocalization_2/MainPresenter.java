package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.content.Context;

import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.iTextController;

public class MainPresenter {

    private final Context mAppContext;
    private iTextController mTextController;
    private iToolbarController mToolbarController;
    private iMainView mMainView;


    public MainPresenter(Context applicationContext) {
        mAppContext = applicationContext;
    }

    public void bindViews(iMainView mainView, iTextController textController, iToolbarController toolbarController) {
        mMainView = mainView;
        mTextController = textController;
        mToolbarController = toolbarController;

        startOrContinueWork();
    }

    public void unbindViews() {
        mTextController = null;
        mToolbarController = null;
    }

    private void startOrContinueWork() {
        if (mTextController.hasText())
            continueWork();
        else
            startWork();
    }

    private void startWork() {
        mMainView.showProgressMessage(R.string.loading_book);

        mTextController.setText(
                RawBookLoader.readBookFromResource(mAppContext, R.raw.book1),
                () -> mMainView.hideProgressMessage()
        );
    }

    private void continueWork() {

    }

}
