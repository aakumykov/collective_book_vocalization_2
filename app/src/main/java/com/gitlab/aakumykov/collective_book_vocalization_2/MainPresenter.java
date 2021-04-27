package com.gitlab.aakumykov.collective_book_vocalization_2;

public class MainPresenter {

    private iTextController mTextController;
    private iToolbarController mToolbarController;


    public void bindViews(iTextController textController, iToolbarController toolbarController) {
        mTextController = textController;
        mToolbarController = toolbarController;
    }

    public void unbindViews() {
        mTextController = null;
        mToolbarController = null;
    }


}
