package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

public class MainViewModel extends AndroidViewModel {

    @SuppressLint("StaticFieldLeak")
    private Context mAppContext;


    public MainViewModel(@NonNull Application application) {
        super(application);
        mAppContext = application.getApplicationContext();
    }


}
