package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.view.Menu;
import android.view.View;

public interface iMainView {

    View getBookTextView();
    Menu getMenu();

    void showProgressMessage(int stringResourceId);
    void showProgressMessage(String text);
    void hideProgressMessage();
    void showError(String errorMsg);
}
