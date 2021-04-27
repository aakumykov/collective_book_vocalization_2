package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;

public class MainPresenter implements LifecycleObserver {

    private iMainView mMainView;
    private iTextController mTextController;
    private iToolbarController mToolbarController;

    public MainPresenter(iMainView mainView) {
        mMainView = mainView;
    }

    /*public void bindViews(iTextController textController, iToolbarController toolbarController) {
        mTextController = textController;
        mToolbarController = toolbarController;
    }

    public void unbindViews() {
        mTextController = null;
        mToolbarController = null;
    }*/

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private void onViewStarted() {
        mTextController = mMainView.getTextController();
        mToolbarController = mMainView.getToolbarController();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private void onViewStopped() {
        mTextController = null;
        mToolbarController = null;
    }
}
