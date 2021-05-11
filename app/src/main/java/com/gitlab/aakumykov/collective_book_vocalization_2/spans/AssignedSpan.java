package com.gitlab.aakumykov.collective_book_vocalization_2.spans;

import android.content.Context;

import androidx.annotation.ColorInt;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class AssignedSpan extends SentenceSpan {

    public AssignedSpan(Context context, Sentence sentence) {
        super(context, sentence);
    }

    @Override
    @ColorInt
    protected int getFgColor() {
        return getContext().getResources().getColor(R.color.assigned_sentence_fg);
    }

    @Override
    @ColorInt
    protected int getBgColor() {
        return getContext().getResources().getColor(R.color.assigned_sentence_bg);
    }
}
