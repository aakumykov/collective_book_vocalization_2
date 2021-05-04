package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;

import com.gitlab.aakumykov.collective_book_vocalization_2.events.TextChangedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.TextLoadedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle.ActivityStopedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.spans.AssignedSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.spans.SavedSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.spans.SentenceSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.spans.UnassignedSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.spans.VocalizedSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.TextDisplayedEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

import java.util.ArrayList;
import java.util.List;

public class TextController {

    private interface iTextProcessedCallback {
        void onTextProcessed();
    }

    private View mRootView;
    private TextView mTextView;
    private Context mContext;
    private EventBus mEventBus;

    public TextController(View rootView) {
        mRootView = rootView;
        mContext = mRootView.getContext();

        mEventBus = EventBus.getDefault();
        mEventBus.register(this);

        mTextView = (TextView) mRootView;
        mTextView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Subscribe
    public void onViewStopped(ActivityStopedEvent activityStopedEvent) {
        mEventBus.unregister(this);
        mRootView = null;
        mTextView = null;
        mContext = null;
    }

    @Subscribe
    public void displayText(TextLoadedEvent textLoadedEvent) {
        displaySentenceList(
                new ArrayList<>(textLoadedEvent.getSentenceList())
        );
    }

    @Subscribe
    public void onTextChanged(TextChangedEvent textChangedEvent) {
        displaySentenceList(
                textChangedEvent.getSentenceList()
        );
    }


    private void displaySentenceList(List<Sentence> sentenceList) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();

        for (Sentence aSentence : sentenceList) {

            if (aSentence.isNewParagraph()) {
                spannableStringBuilder.append("\n");
                spannableStringBuilder.append("  ");
            }

            SentenceSpan sentenceSpan = prepareSpanForSentence(aSentence);

            sentenceSpan.setClickListener(() -> {
                onSentenceClicked(aSentence);
            });

            Spannable spannable = wrapSpanToSpannable(aSentence, sentenceSpan);

            spannableStringBuilder.append(spannable);

            spannableStringBuilder.append(" ");
        }

        mTextView.setText(spannableStringBuilder);

        mEventBus.post(new TextDisplayedEvent());
    }

    private SentenceSpan prepareSpanForSentence(Sentence sentence) {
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


    private void onSentenceClicked(Sentence sentence) {
        mEventBus.post(new SentenceClickedEvent(sentence));
    }
}


