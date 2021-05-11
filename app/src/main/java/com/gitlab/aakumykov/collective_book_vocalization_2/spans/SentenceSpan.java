package com.gitlab.aakumykov.collective_book_vocalization_2.spans;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.ColorUtils;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.iSentenceClickListener;

public abstract class SentenceSpan extends ClickableSpan {

    private final Context mContext;
    private final Sentence mSentence;

    private iSentenceClickListener mSentenceClickListener;


    public SentenceSpan(Context context, Sentence sentence) {
        mContext = context;
        mSentence = sentence;
    }


    protected abstract int getFgColorId();
    protected abstract int getBgColorId();
    protected int getSelectedBgColorId() {
        return R.color.default_selected_background_color;
    }


    @Override
    public void onClick(@NonNull View widget) {
        mSentenceClickListener.onSentenceClicked();
    }

    @Override
    public void updateDrawState(@NonNull TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);

        textPaint.setColor(getColor(getFgColorId()));

        if (mSentence.isSelected())
            textPaint.bgColor = ColorUtils.HSLToColor(new float[]{
                    50,
                    1f,
                    0.9f
            });
        else
            textPaint.bgColor = ColorUtils.HSLToColor(new float[]{
                    0,
                    1f,
                    1f
            });;
    }

    private int getColor(int colorId) {
        return ResourcesCompat.getColor(mContext.getResources(), colorId, null);
    }


    public void setClickListener(iSentenceClickListener clickListener) {
        mSentenceClickListener = clickListener;
    }
}
