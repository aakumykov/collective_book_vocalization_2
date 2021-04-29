package com.gitlab.aakumykov.collective_book_vocalization_2.spans;

import android.content.Context;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class UnassignedSpan extends SentenceSpan {


    public UnassignedSpan(Context context, Sentence sentence) {
        super(context, sentence);
    }

    @Override
    protected int getFgColorId() {
        return R.color.unassigned_sentence_fg;
    }

    @Override
    protected int getBgColorId() {
        return R.color.unassigned_sentence_bg;
    }
}
