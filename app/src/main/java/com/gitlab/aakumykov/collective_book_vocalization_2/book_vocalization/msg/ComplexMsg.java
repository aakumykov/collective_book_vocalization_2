package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.msg;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public abstract class ComplexMsg {

    @Nullable
    private String mErrorMsg;

    private int mMessageId = 0;


    public ComplexMsg(@Nullable String mErrorMsg) {
        this.mErrorMsg = mErrorMsg;
    }

    public ComplexMsg(int mMessageId) {
        this.mMessageId = mMessageId;
    }


    @NonNull
    public String getText(@NonNull Context context) {
        if (mMessageId > 0)
            return context.getResources().getString(mMessageId);
        else
            return mErrorMsg;
    }

}
