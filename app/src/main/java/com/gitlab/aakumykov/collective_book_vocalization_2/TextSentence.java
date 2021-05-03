package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.NonNull;

public class TextSentence {

    private final String mText;
    private final String mTailCharacter;

    public TextSentence(String text, String tailCharacter) {
        mText = text;
        mTailCharacter = tailCharacter;
    }

    @NonNull
    @Override
    public String toString() {
        return mText + mTailCharacter + " ";
    }
}
