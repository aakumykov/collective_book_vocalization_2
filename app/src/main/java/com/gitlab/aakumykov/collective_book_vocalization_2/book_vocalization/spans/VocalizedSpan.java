package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.spans;

import android.content.Context;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class VocalizedSpan extends SentenceSpan {

    public VocalizedSpan(Context context, Sentence sentence) {
        super(context, sentence);
    }

    @Override
    protected int getBasicColor() {
        return getSentence().getHero().getBasicColor();
    }

    @Override
    public int getFgColor() {
        return adjustBasicColor(
                getDimension(R.dimen.vocalized_span_fg_color_saturation),
                getDimension(R.dimen.vocalized_span_fg_color_lightness)
        );
    }

    @Override
    public int getBgColor() {
        return adjustBasicColor(
                getDimension(R.dimen.vocalized_span_bg_color_saturation),
                getDimension(R.dimen.vocalized_span_bg_color_lightness)
        );
    }}
