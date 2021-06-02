package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

public class MainViewModel extends AndroidViewModel {

    private MainPresenter mPresenter;


    public MainViewModel(@NonNull Application application) {
        super(application);
    }


    public boolean hasPresenter() {
        return null != mPresenter;
    }

    public void storePresenter(@NonNull MainPresenter presenter) {
        mPresenter = presenter;
    }

    @NonNull
    public MainPresenter getPresenter() {
        if (null == mPresenter)
            throw new IllegalStateException("Попытка получить свойство mPresenter до того, как оно инициализировано");

        return mPresenter;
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
