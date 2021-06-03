package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

public class MainViewModel extends AndroidViewModel {

    private MainPresenter mPresenter;
    private MainPresenter2 mPresenter2;


    public MainViewModel(@NonNull Application application) {
        super(application);
    }


    public boolean hasPresenter() {
        return null != mPresenter;
    }

    public boolean hasPresenter2() {
        return null != mPresenter2;
    }


    public void storePresenter(@NonNull MainPresenter presenter) {
        mPresenter = presenter;
    }

    public void storePresenter2(@NonNull MainPresenter2 presenter2) {
        mPresenter2 = presenter2;
    }


    @NonNull
    public MainPresenter getPresenter() {
        if (null == mPresenter)
            throw new IllegalStateException("Попытка получить свойство mPresenter до того, как оно инициализировано");

        return mPresenter;
    }

    @NonNull
    public MainPresenter2 getPresenter2() {
        if (null == mPresenter2)
            throw new IllegalStateException("Попытка получить свойство mPresenter2 до того, как оно инициализировано");

        return mPresenter2;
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
