package com.gitlab.aakumykov.collective_book_vocalization_2.sentence_modes;

public class DummySentenceMode extends SentenceMode {

    public final static String NAME = "DUMMY";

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
