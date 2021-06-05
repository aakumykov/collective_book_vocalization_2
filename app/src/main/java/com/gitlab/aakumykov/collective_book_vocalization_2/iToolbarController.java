package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.view.Menu;

import androidx.annotation.NonNull;

public interface iToolbarController {

    public void setMenu(@NonNull Menu menu);

    void setInactiveMode();

    void setUnassignedMode();

    void setAssignedMode();

    void setVocalizedMode();
}
