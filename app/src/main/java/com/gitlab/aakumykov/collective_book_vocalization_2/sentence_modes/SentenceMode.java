package com.gitlab.aakumykov.collective_book_vocalization_2.sentence_modes;

public abstract class SentenceMode {

    private boolean mIsSparsed;
    private boolean mIsSameCharacter;

    public abstract int fgColorId();
    public abstract int bgColorId();

    public abstract String getName();

    public void setIsSparsed(boolean b) {
        mIsSparsed = b;
    }
    public boolean isSparsed() {
        return mIsSparsed;
    }

    public void setIsSameCharacter(boolean b) {
        mIsSameCharacter = b;
    }
    public boolean isSameCharacter() {
        return mIsSameCharacter;
    }

}
