package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Optional;

public abstract class BasicActivity extends AppCompatActivity {

    protected void setPageTitle(@StringRes int stringResourceId) {
        actionBar().ifPresent(actionBar -> actionBar.setTitle(stringResourceId));
    }

    protected void setPageTitle(String title) {
        actionBar().ifPresent(actionBar -> actionBar.setTitle(title));
    }

    protected void activateUpButton() {
        actionBar().ifPresent(actionBar -> actionBar.setDisplayHomeAsUpEnabled(true));
    }

    protected void showToast(@StringRes int stringResourceId) {
        showToast(getString(stringResourceId));
    }

    protected void showToast(@NonNull String text) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show();
    }

    private Optional<ActionBar> actionBar() {
        return Optional.ofNullable(getSupportActionBar());
    }
}
