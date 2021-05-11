package com.gitlab.aakumykov.collective_book_vocalization_2.spans;

import android.content.Context;

import com.gitlab.aakumykov.collective_book_vocalization_2.Character;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class AssignedSpan extends SentenceSpan {

    private final float FG_SATURATION = 0.5f;
    private final float BG_SATURATION = 0.5f;
    private Character mCharacter;

    public AssignedSpan(Context context, Sentence sentence) {
        super(context, sentence);
        mCharacter = getSentence().getCharacter();
    }

    @Override
    protected int getFgColor() {
        return SpanColorHelper.makeColor(mCharacter.getBasicColor(), FG_SATURATION);
    }

    @Override
    protected int getBgColor() {
        return SpanColorHelper.makeColor(mCharacter.getBasicColor(), BG_SATURATION);
    }


}
