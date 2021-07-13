package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.spans;

import android.content.Context;

import androidx.core.graphics.ColorUtils;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class SavedSpan extends SentenceSpan {


    public SavedSpan(Context context, Sentence sentence) {
        super(context, sentence);
    }

    @Override
    protected int getBasicColor() {
        return getSentence().getHero().getBasicColor();
    }

    @Override
    public int getFgColor() {
        return adjustBasicColor(
                getDimension(R.dimen.saved_span_fg_color_saturation),
                getDimension(R.dimen.saved_span_fg_color_lightness)
        );
    }

    @Override
    public int getBgColor() {
        return adjustBasicColor(
                getDimension(R.dimen.saved_span_bg_color_saturation),
                getDimension(R.dimen.saved_span_bg_color_lightness)
        );
    }

    @Override
    public int getSelectedFgColor() {
        return getFgColor();
    }

    @Override
    public int getSelectedBgColor() {
        return ColorUtils.HSLToColor(new float[]{
                0,
                0f,
                0.9f
        });
    }
}
