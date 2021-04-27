package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.content.Context;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.eSentenceMode;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.iTextController;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.iToolbarController;

public class MainPresenter implements iTextController.iSentenceClickedCallback {

    private final Context mAppContext;
    private iTextController mTextController;
    private iToolbarController mToolbarController;
    private iMainView mMainView;


    public MainPresenter(Context applicationContext) {
        mAppContext = applicationContext;
    }

    public void bindViews(iMainView mainView, iTextController textController, iToolbarController toolbarController) {

        mMainView = mainView;

        mTextController = textController; //
        mToolbarController = toolbarController; //

        startOrContinueWork();
    }

    public void unbindViews() {
        mTextController.unbindViews();
        mToolbarController.unbindViews();

        mTextController = null;
        mToolbarController = null;
    }

    @Override
    public void onSentenceClicked(Sentence sentence) {

        eSentenceMode sentenceMode = sentence.getMode();

        switch (sentenceMode) {
            case UNASSIGNED:
                break;

            case ASSIGNED:
                break;

            case VOCALIZED:
                break;

            case SAVED:
                break;

            default:
                throw new IllegalArgumentException("Неизвестное значение sentenceMode: "+sentenceMode);
        }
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


    public void onAssignButtonClicked() {

    }

    public void onVocalizeButtonClicked() {

    }

    public void onPlayButtonClicked() {

    }
}
