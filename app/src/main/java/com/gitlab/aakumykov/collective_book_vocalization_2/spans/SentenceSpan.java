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


    protected abstract int getFgColor();
    protected abstract int getBgColor();
    protected int getSelectedBgColor() {
        return mContext.getResources().getColor(R.color.default_selected_background_color);
    }


    @Override
    public void onClick(@NonNull View widget) {
        mSentenceClickListener.onSentenceClicked();
    }

    @Override
    public void updateDrawState(@NonNull TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);

//        textPaint.setColor(getFgColor());

        textPaint.setColor(
                ColorUtils.HSLToColor(
                        new float[]{
                            180,
                            0.5f,
                            0.5f
                        }
                )
        );

        if (mSentence.isSelected()) {
//            textPaint.bgColor = getSelectedBgColor();

            textPaint.bgColor = ColorUtils.HSLToColor(
                    new float[]{
                            180,
                            0.5f,
                            0.8f
                    }
            );
        }
        else {
//            textPaint.bgColor = getBgColor();

            textPaint.bgColor = ColorUtils.HSLToColor(
                    new float[]{
                            180,
                            0.5f,
                            0.1f
                    }
            );
        }
    }


    public Context getContext() {
        return mContext;
    }

    private int getColor(int colorId) {
        return ResourcesCompat.getColor(mContext.getResources(), colorId, null);
    }

    public Sentence getSentence() {
        return mSentence;
    }

    public void setClickListener(iSentenceClickListener clickListener) {
        mSentenceClickListener = clickListener;
    }
}
