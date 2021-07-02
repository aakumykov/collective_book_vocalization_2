package com.gitlab.aakumykov.collective_book_vocalization_2.sentence_modes;

public class MixedSentenceMode extends SentenceMode {

    public final static String NAME = "ANASSIGNED";

    @Override
    public int fgColorId() {
        throw new UnsupportedOperationException();
    }

    @Override
    public int bgColorId() {
        throw new UnsupportedOperationException();
    }

    @Override
    public String getName() {
        return NAME;
    }
}
