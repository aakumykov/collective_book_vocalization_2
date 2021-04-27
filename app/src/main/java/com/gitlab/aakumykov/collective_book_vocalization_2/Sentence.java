package com.gitlab.aakumykov.collective_book_vocalization_2;

public class Sentence {

    private final String mKey;
    private final String mText;
    private final boolean mIsNewParagraph;

    public Sentence(String key, String text, boolean isNewParagraph) {
        mKey = key;
        mText = text;
        mIsNewParagraph = isNewParagraph;
    }

    public String getText() {
        return mText;
    }

    public boolean isNewParagraph() {
        return mIsNewParagraph;
    }
}
