package com.gitlab.aakumykov.collective_book_vocalization_2.sentence;

public class Sentence {

    private final String mKey;
    private final String mText;
    private final boolean mIsNewParagraph;
    private eSentenceMode mSentenceMode = eSentenceMode.UNASSIGNED;


    public Sentence(String key, String text, boolean isNewParagraph) {
        mKey = key;
        mText = text;
        mIsNewParagraph = isNewParagraph;
    }


    public eSentenceMode getMode() {
        return mSentenceMode;
    }

    public void setSentenceMode(eSentenceMode sentenceMode) {
        mSentenceMode = sentenceMode;
    }

/*
    public boolean is(eSentenceMode mode) {
        return mSentenceMode.equals(mode);
    }
*/


    public String getText() {
        return mText;
    }

    public boolean isNewParagraph() {
        return mIsNewParagraph;
    }
}
