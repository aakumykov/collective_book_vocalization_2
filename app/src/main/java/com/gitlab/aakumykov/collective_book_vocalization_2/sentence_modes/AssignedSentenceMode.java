package com.gitlab.aakumykov.collective_book_vocalization_2.sentence_modes;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;

public class AssignedSentenceMode extends SentenceMode {

    public final static String NAME = "ANASSIGNED";

    @Override
    public int fgColorId() {
        return R.color.assigned_sentence_fg;
    }

    @Override
    public int bgColorId() {
        return R.color.assigned_sentence_fg;
    }

    @Override
    public String getName() {
        return NAME;
    }
}
