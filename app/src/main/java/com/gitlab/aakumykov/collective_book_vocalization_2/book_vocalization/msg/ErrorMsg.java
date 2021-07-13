package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.msg;

import androidx.annotation.Nullable;

public class ErrorMsg extends ComplexMsg {

    public ErrorMsg(@Nullable String mErrorMsg) {
        super(mErrorMsg);
    }

    public ErrorMsg(int mMessageId) {
        super(mMessageId);
    }
}
