package com.gitlab.aakumykov.collective_book_vocalization_2;

public interface iMainView {
    void showProgressMessage(int stringResourceId);
    void showProgressMessage(String text);
    void hideProgressMessage();
    void showError(String errorMsg);

    void showArtistAssignDialog();
}
