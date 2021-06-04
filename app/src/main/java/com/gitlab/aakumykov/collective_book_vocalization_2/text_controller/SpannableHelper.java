package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.spans.SentenceSpan;

public class SpannableHelper {

    public static Spannable wrapSpanToSpannable(@NonNull Sentence sentence, @NonNull SentenceSpan sentenceSpan) {
        Spannable spannable = new SpannableString(sentence.getText());
        spannable.setSpan(sentenceSpan, 0, spannable.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        return spannable;
    }
}
