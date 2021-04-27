package com.gitlab.aakumykov.collective_book_vocalization_2.spans;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

import androidx.annotation.NonNull;

public abstract class SentenceSpan extends ClickableSpan {

    private View.OnClickListener mClickListener;

    @Override
    public void onClick(@NonNull View widget) {
        mClickListener.onClick(widget);
    }

    @Override
    public void updateDrawState(@NonNull TextPaint textPaint) {
        super.updateDrawState(textPaint);

        textPaint.setUnderlineText(false);
    }

    public void setClickListener(View.OnClickListener clickListener) {
        mClickListener = clickListener;
    }
}
