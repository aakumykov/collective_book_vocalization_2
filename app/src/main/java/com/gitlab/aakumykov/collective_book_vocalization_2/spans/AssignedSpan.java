package com.gitlab.aakumykov.collective_book_vocalization_2.spans;

import android.content.Context;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class AssignedSpan extends SentenceSpan {

    public AssignedSpan(Context context, Sentence sentence) {
        super(context, sentence);
    }

    @Override
    protected int getFgColorId() {
        return R.color.assigned_sentence_fg;
    }

    @Override
    protected int getBgColorId() {
        return R.color.assigned_sentence_bg;
    }
}
