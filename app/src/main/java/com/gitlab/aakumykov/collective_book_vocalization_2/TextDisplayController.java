package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.SentencePOJO;
import com.gitlab.aakumykov.collective_book_vocalization_2.spans.SentenceSpan;

import java.util.List;

public class TextDisplayController {

    private final TextView mTextView;
    private final SpansCreator mSpansCreator;


    public TextDisplayController(TextView bookTextView, SpansCreator spansCreator) {
        mTextView = bookTextView;
        mSpansCreator = spansCreator;
    }


    public void displaySentenceList(List<SentencePOJO> sentencePOJOList) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();

        boolean isFirstSentence = true;

        for (SentencePOJO sentencePOJO : sentencePOJOList) {

            SentenceSpan sentenceSpan = mSpansCreator.wrapSentenceToSpan(sentencePOJO);

            Spannable spannable = wrapSpanToSpannable(sentencePOJO, sentenceSpan);

            if (isFirstSentence) {
                spannableStringBuilder.append("\t");
                isFirstSentence = false;
            }
            else if (sentencePOJO.isNewParagraph()) {
                spannableStringBuilder.append("\n\t");
            }

            spannableStringBuilder.append(spannable);
        }

        mTextView.setText(spannableStringBuilder);

        mTextView.setMovementMethod(LinkMovementMethod.getInstance());

    }


    private Spannable wrapSpanToSpannable(@NonNull SentencePOJO sentencePOJO, @NonNull SentenceSpan sentenceSpan) {
        Spannable spannable = new SpannableString(sentencePOJO.getText());
        spannable.setSpan(sentenceSpan, 0, spannable.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        return spannable;
    }
}
