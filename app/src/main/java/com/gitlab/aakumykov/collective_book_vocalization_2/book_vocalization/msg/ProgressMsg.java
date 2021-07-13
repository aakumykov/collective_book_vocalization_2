package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.msg;

import androidx.annotation.Nullable;

public class ProgressMsg extends ComplexMsg {

    public ProgressMsg(@Nullable @org.jetbrains.annotations.Nullable String mErrorMsg) {
        super(mErrorMsg);
    }

    public ProgressMsg(int mMessageId) {
        super(mMessageId);
    }
}
