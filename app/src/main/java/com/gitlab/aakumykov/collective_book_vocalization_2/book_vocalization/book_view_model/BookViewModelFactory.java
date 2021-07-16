package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.book_view_model;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

public class BookViewModelFactory extends ViewModelProvider.NewInstanceFactory {

    @NonNull
    private final Application mApplication;

    public BookViewModelFactory(@NonNull Application application) {
        mApplication = application;
    }

    @SuppressWarnings("unchecked") @NonNull @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        return (T) new BookVocalizationViewModel(mApplication);
    }

}