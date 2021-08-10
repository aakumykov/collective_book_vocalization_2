package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.utils;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.Config;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.spans.SentenceSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

public class TextDisplayController {

    private final TextView mTextView;
    private final SpansCreator mSpansCreator;


    public TextDisplayController(TextView bookTextView, SpansCreator spansCreator) {
        mTextView = bookTextView;
        mSpansCreator = spansCreator;
    }


    public void displaySentenceList(List<Sentence> sentenceList) {

        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();

        boolean isFirstSentence = true;

        for (Sentence sentence : sentenceList) {

            SentenceSpan sentenceSpan = mSpansCreator.wrapSentenceToSpan(sentence);

            Spannable spannable = wrapSpanToSpannable(sentence, sentenceSpan);

            if (isFirstSentence) {
                spannableStringBuilder.append(Config.FIRST_LINE_INDENT);
                isFirstSentence = false;
            }
            else if (sentence.isNewParagraph()) {
                spannableStringBuilder.append(Config.PARAGRAPH_SEPARATOR);
                spannableStringBuilder.append(Config.FIRST_LINE_INDENT);
            }

            spannableStringBuilder.append(spannable);

            spannableStringBuilder.append(Config.SENTENCE_SEPARATOR);
        }

        mTextView.setText(spannableStringBuilder);

        mTextView.setMovementMethod(LinkMovementMethod.getInstance());

    }


    private Spannable wrapSpanToSpannable(@NonNull Sentence sentence, @NonNull SentenceSpan sentenceSpan) {
        Spannable spannable = new SpannableString(sentence.getText());
        spannable.setSpan(sentenceSpan, 0, spannable.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        return spannable;
    }
}
