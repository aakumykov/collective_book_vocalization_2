package com.gitlab.aakumykov.collective_book_vocalization_2.spans;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

import androidx.annotation.ColorInt;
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


    protected abstract int getFgColor();
    protected abstract int getBgColor();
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

        // Текст
        @ColorInt int fgColor = getFgColor();
        float[] colorComponents = new float[3];
        ColorUtils.colorToHSL(fgColor, colorComponents);

        int newFgColor = ColorUtils.HSLToColor(new float[]{
                colorComponents[0],
                1f,
                0.9f
        });

        textPaint.setColor(newFgColor);

        // Фон
        if (mSentence.isSelected())
            textPaint.bgColor = ColorUtils.HSLToColor(new float[]{
                    150,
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

    public Context getContext() {
        return mContext;
    }
}
