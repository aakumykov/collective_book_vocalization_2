package com.gitlab.aakumykov.collective_book_vocalization_2.spans;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.iSentenceClickListener;

public abstract class SentenceSpan extends ClickableSpan {

    private final int mFgColor;
    private final int mBgColor;
    private iSentenceClickListener mSentenceClickListener;


    public SentenceSpan(int fgColor, int bgColor) {
        mFgColor = fgColor;
        mBgColor = bgColor;
    }


    @Override
    public void onClick(@NonNull View widget) {
        mSentenceClickListener.onSentenceClicked();
    }

    @Override
    public void updateDrawState(@NonNull TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        textPaint.setColor(mFgColor);
        textPaint.bgColor = mBgColor;
    }


    public void setClickListener(iSentenceClickListener clickListener) {
        mSentenceClickListener = clickListener;
    }
}
