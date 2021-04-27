package com.gitlab.aakumykov.collective_book_vocalization_2.spans;

import android.text.TextPaint;

import androidx.annotation.NonNull;

public class UnassignedSpan extends SentenceSpan {

    private final int mFgColor;
    private final int mBgColor;

    public UnassignedSpan(int fgColor, int bgColorId) {
        this.mFgColor = fgColor;
        this.mBgColor = bgColorId;
    }

    @Override
    public void updateDrawState(@NonNull TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(mFgColor);
        textPaint.bgColor = mBgColor;
    }
}
