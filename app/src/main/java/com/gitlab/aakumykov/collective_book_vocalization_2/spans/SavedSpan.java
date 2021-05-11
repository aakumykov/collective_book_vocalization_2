package com.gitlab.aakumykov.collective_book_vocalization_2.spans;

import android.content.Context;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class SavedSpan extends SentenceSpan {


    public SavedSpan(Context context, Sentence sentence) {
        super(context, sentence);
    }

    @Override
    protected int getFgColor() {
        return R.color.saved_sentence_fg;
    }

    @Override
    protected int getBgColor() {
        return R.color.saved_sentence_bg;
    }
}
