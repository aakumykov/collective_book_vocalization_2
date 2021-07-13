package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.utils;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.spans.AssignedSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.spans.SavedSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.spans.SentenceSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.spans.UnassignedSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.spans.VocalizedSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class SpansCreator {

    @NonNull
    private final Context mContext;

    public SpansCreator(@NonNull Context mContext) {
        this.mContext = mContext;
    }

    public SentenceSpan wrapSentenceToSpan(@NonNull Sentence sentence) {

        switch (sentence.getMode()) {
            case ASSIGNED:
                return createAssignedSpan(sentence);
            case VOCALIZED:
                return createVocalizedSpan(sentence);
            case SAVED:
                return createSavedSpan(sentence);
            default:
                return createUnassignedSpan(sentence);
        }
    }

    private SentenceSpan createUnassignedSpan(Sentence sentence) {
        return new UnassignedSpan(mContext, sentence);
    }

    private SentenceSpan createAssignedSpan(Sentence sentence) {
        return new AssignedSpan(mContext, sentence);
    }

    private SentenceSpan createVocalizedSpan(Sentence sentence) {
        return new VocalizedSpan(mContext, sentence);
    }

    private SentenceSpan createSavedSpan(Sentence sentence) {
        return new SavedSpan(mContext, sentence);
    }

    private Spannable wrapSpanToSpannable(Sentence sentence, SentenceSpan sentenceSpan) {
        Spannable spannable = new SpannableString(sentence.getText());
        spannable.setSpan(sentenceSpan, 0, spannable.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        return spannable;
    }

}
