package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.SentencePOJO;
import com.gitlab.aakumykov.collective_book_vocalization_2.spans.AssignedSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.spans.SavedSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.spans.SentenceSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.spans.UnassignedSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.spans.VocalizedSpan;

public class SpansCreator {

    @NonNull
    private final Context mContext;

    public SpansCreator(@NonNull Context mContext) {
        this.mContext = mContext;
    }

    public SentenceSpan wrapSentenceToSpan(@NonNull SentencePOJO sentencePOJO) {

        switch (sentencePOJO.getMode()) {
            case ASSIGNED:
                return createAssignedSpan(sentencePOJO);
            case VOCALIZED:
                return createVocalizedSpan(sentencePOJO);
            case SAVED:
                return createSavedSpan(sentencePOJO);
            default:
                return createUnassignedSpan(sentencePOJO);
        }
    }

    private SentenceSpan createUnassignedSpan(SentencePOJO sentencePOJO) {
        return new UnassignedSpan(mContext, sentencePOJO);
    }

    private SentenceSpan createAssignedSpan(SentencePOJO sentencePOJO) {
        return new AssignedSpan(mContext, sentencePOJO);
    }

    private SentenceSpan createVocalizedSpan(SentencePOJO sentencePOJO) {
        return new VocalizedSpan(mContext, sentencePOJO);
    }

    private SentenceSpan createSavedSpan(SentencePOJO sentencePOJO) {
        return new SavedSpan(mContext, sentencePOJO);
    }

    private Spannable wrapSpanToSpannable(SentencePOJO sentencePOJO, SentenceSpan sentenceSpan) {
        Spannable spannable = new SpannableString(sentencePOJO.getText());
        spannable.setSpan(sentenceSpan, 0, spannable.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        return spannable;
    }

}
