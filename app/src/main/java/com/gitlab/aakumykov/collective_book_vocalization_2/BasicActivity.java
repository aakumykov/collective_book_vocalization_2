package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.StringRes;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Optional;

public abstract class BasicActivity extends AppCompatActivity {

    protected void setPageTitle(@StringRes int stringResourceId) {
        actionBar().ifPresent(actionBar -> actionBar.setTitle(stringResourceId));
    }

    protected void activateUpButton() {
        actionBar().ifPresent(actionBar -> actionBar.setDisplayHomeAsUpEnabled(true));
    }

    private Optional<ActionBar> actionBar() {
        return Optional.ofNullable(getSupportActionBar());
    }
}
