package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import com.gitlab.aakumykov.collective_book_vocalization_2.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.eSentenceMode;

import java.util.ArrayList;
import java.util.List;

public class TextController implements iTextController {

    private View mRootView;
    private TextView mTextView;
    private List<Sentence> mSentenceList = new ArrayList<>();

    public TextController(View rootView) {
        mRootView = rootView;

        if (mRootView instanceof TextView)
            mTextView = (TextView) mRootView;
        else
            throw new IllegalArgumentException("rootView должен быть типа TextView, сейчас он: "+mRootView.getClass());
    }


    @Override
    public void setText(String text) {
        mTextView.setText(text);
    }

    @Override
    public void setText(List<Sentence> sentenceList, iTextController.SetTextCallback callback) {
        StringBuilder stringBuilder = new StringBuilder();

        for (Sentence aSentence : sentenceList) {

            if (aSentence.isNewParagraph())
                stringBuilder.append("\n");

            stringBuilder.append(aSentence.getText());

            stringBuilder.append(" ");
        }

        mTextView.setText(stringBuilder.toString());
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
