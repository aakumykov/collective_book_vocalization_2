package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.spans;

import android.content.Context;

import androidx.annotation.ColorInt;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class AssignedSpan extends SentenceSpan {

    public AssignedSpan(Context context, Sentence sentence) {
        super(context, sentence);
    }

    @Override
    protected int getBasicColor() {
        Sentence sentence = getSentence();
        Hero hero = sentence.getHero();
        return hero.getBasicColor();
    }

    @Override @ColorInt
    public int getFgColor() {
        return adjustBasicColor(
                getDimension(R.dimen.assigned_span_fg_color_saturation),
                getDimension(R.dimen.assigned_span_fg_color_lightness)
        );
    }

    @Override @ColorInt
    public int getBgColor() {
        return adjustBasicColor(
                getDimension(R.dimen.assigned_span_bg_color_saturation),
                getDimension(R.dimen.assigned_span_bg_color_lightness)
        );
    }

    @Override
    public int getSelectedBgColor() {
        return getFgColor();
    }

    @Override
    public int getSelectedFgColor() {
        return getContext().getResources().getColor(R.color.white);
    }
}
