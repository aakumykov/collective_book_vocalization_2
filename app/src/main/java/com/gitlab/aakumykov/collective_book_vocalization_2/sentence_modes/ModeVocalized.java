package com.gitlab.aakumykov.collective_book_vocalization_2.sentence_modes;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;

public class ModeVocalized extends ModeOfSentence {

    @Override
    public int fgColorId() {
        return R.color.vocalized_sentence_fg;
    }

    @Override
    public int bgColorId() {
        return R.color.vocalized_sentence_bg;
    }

}
