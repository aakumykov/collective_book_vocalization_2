package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;

import androidx.core.content.res.ResourcesCompat;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.eSentenceMode;
import com.gitlab.aakumykov.collective_book_vocalization_2.spans.UnassignedSpan;

import java.util.ArrayList;
import java.util.List;

public class TextController implements iTextController {

    private List<Sentence> mSentenceList = new ArrayList<>();

    private View mRootView;
    private TextView mTextView;
    private Context mContext;

    private iSentenceClickedCallback mSentenceClickCallback;


    public TextController(View rootView) {
        mRootView = rootView;
        mContext = mRootView.getContext();

        if (mRootView instanceof TextView) {
            mTextView = (TextView) mRootView;
            mTextView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        else
            throw new IllegalArgumentException("rootView должен быть типа TextView, сейчас он: "+mRootView.getClass());
    }

    public void setSentenceClickCallback(iSentenceClickedCallback sentenceClickCallback) {
        mSentenceClickCallback = sentenceClickCallback;
    }

    @Override
    public void unbindViews() {
        mSentenceClickCallback = null;

        mRootView = null;
        mTextView = null;
        mContext = null;
    }

    @Override
    public void setText(String text) {
        mTextView.setText(text);
    }

    @Override
    public void setText(List<Sentence> sentenceList, iDisplayTextCallback callback) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();

        for (Sentence aSentence : sentenceList) {

            if (aSentence.isNewParagraph())
                spannableStringBuilder.append("\n");

            Spannable spannable = new SpannableString(aSentence.getText());

            int fgColorId = ResourcesCompat.getColor(mContext.getResources(), R.color.unassigned_sentence_fg, null);
            int bgColorId = ResourcesCompat.getColor(mContext.getResources(), R.color.unassigned_sentence_bg, null);

            UnassignedSpan unassignedSpan = new UnassignedSpan(fgColorId, bgColorId);

            unassignedSpan.setClickListener(v -> {
                mSentenceClickCallback.onSentenceClicked(aSentence);
            });

            spannable.setSpan(unassignedSpan, 0, spannable.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

            spannableStringBuilder.append(spannable);

            spannableStringBuilder.append(" ");
        }

        mTextView.setText(spannableStringBuilder);
        callback.onTextDisplayed();
    }

    @Override
    public boolean hasText() {
        return ! TextUtils.isEmpty(
                mTextView.getText().toString().trim()
            );
    }

    @Override
    public void updateSentence(Sentence sentence, eSentenceMode sentenceMode) {
        throw new RuntimeException("Не реализовано");
    }

    @Override
    public void onSentenceClicked(Sentence sentence) {
        throw new RuntimeException("Не реализовано");
    }
}
