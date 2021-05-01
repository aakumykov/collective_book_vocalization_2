package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.TextController;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.ToolbarController;

public class MainViewModel extends AndroidViewModel {

    private MainPresenter mMainPresenter;
    private TextController mTextController;
    private ToolbarController mToolbarController;


    public MainViewModel(@NonNull Application application) {
        super(application);
    }


    // Presenter
    public MainPresenter getMainPresenter() {
        return mMainPresenter;
    }

    public void setMainPresenter(MainPresenter mainPresenter) {
        mMainPresenter = mainPresenter;
    }

    public boolean hasPresenter() {
        return null != mMainPresenter;
    }


    // TextController
    public TextController getTextController() {
        return mTextController;
    }

    public void setTextController(TextController textController) {
        mTextController = textController;
    }

    public boolean hasTextController() {
        return null != mTextController;
    }


    // ToolbarController
    public ToolbarController getToolbarController() {
        return mToolbarController;
    }

    public void setToolbarController(ToolbarController toolbarController) {
        mToolbarController = toolbarController;
    }

    public boolean hasToolbarController() {
        return null != mToolbarController;
    }


    public static class Factory extends ViewModelProvider.NewInstanceFactory {

        @NonNull
        private Application mApplication;

        public Factory(@NonNull Application application) {
            mApplication = application;
        }

        @SuppressWarnings("unchecked")
        @NonNull
        @Override
        public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
            return (T) new MainViewModel(mApplication);
        }
    }
}
