package com.gitlab.aakumykov.collective_book_vocalization_2.spans;

import android.content.Context;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.SentencePOJO;

public class UnassignedSpan extends SentenceSpan {


    public UnassignedSpan(Context context, SentencePOJO sentencePOJO) {
        super(context, sentencePOJO);
    }

    @Override
    protected int getBasicColor() {
        throw new IllegalStateException("Нельзя использовать метод с этим классом, так как его свойству SentencePOJO ещё не назначен персонаж с цветом.");
    }

    @Override
    public int getFgColor() {
        return getContext().getResources().getColor(R.color.unassigned_sentence_fg);
    }

    @Override
    public int getBgColor() {
        return getContext().getResources().getColor(R.color.unassigned_sentence_bg);
    }
}
