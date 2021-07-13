package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.StringRes;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public abstract class BasicActivity extends AppCompatActivity {

    protected void setPageTitle(@StringRes int stringResourceId) {

        ActionBar actionBar = getSupportActionBar();

        if (null != actionBar)
            actionBar.setTitle(stringResourceId);
    }

}
