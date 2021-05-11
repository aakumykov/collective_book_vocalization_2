package com.gitlab.aakumykov.collective_book_vocalization_2.spans;

import android.content.Context;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class UnassignedSpan extends SentenceSpan {


    public UnassignedSpan(Context context, Sentence sentence) {
        super(context, sentence);
    }

    @Override
    protected int getFgColor() {
        return getContext().getResources().getColor(R.color.unassigned_sentence_fg);
    }

    @Override
    protected int getBgColor() {
        return getContext().getResources().getColor(R.color.unassigned_sentence_bg);
    }
}
