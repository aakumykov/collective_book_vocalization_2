package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.Nullable;

public class ErrorMsg extends ComplexMsg {

    public ErrorMsg(@Nullable @org.jetbrains.annotations.Nullable String mErrorMsg) {
        super(mErrorMsg);
    }

    public ErrorMsg(int mMessageId) {
        super(mMessageId);
    }
}
