package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.content.Context;

import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.iTextController;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.iToolbarController;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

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

        EventBus.getDefault().register(this);

        startOrContinueWork();
    }

    public void unbindViews() {
        EventBus.getDefault().unregister(this);

        mTextController.unbindViews();
        mToolbarController.unbindViews();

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

        mTextController.setText(RawBookLoader.readBookFromResource(mAppContext, R.raw.book1));
    }

    private void continueWork() {

    }

    @Subscribe
    public void onBookLoaded(BookLoadedEvent bookLoadedEvent) {
        mMainView.hideProgressMessage();
    }



}
