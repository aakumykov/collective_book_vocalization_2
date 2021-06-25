package com.gitlab.aakumykov.collective_book_vocalization_2.text_controller;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;

import com.gitlab.aakumykov.collective_book_vocalization_2.SpansCreator;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.TextChangedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.TextLoadedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.SentencePOJO;
import com.gitlab.aakumykov.collective_book_vocalization_2.spans.SentenceSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.TextDisplayedEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

import java.util.ArrayList;
import java.util.List;

public class TextController {

    private View mRootView;
    private TextView mTextView;
    private Context mContext;
    private EventBus mEventBus = EventBus.getDefault();
    private SpansCreator mSpansCreator;

    public TextController(View rootView) {
        mRootView = rootView;
        mContext = mRootView.getContext();
        mSpansCreator = new SpansCreator(mContext);

        mTextView = (TextView) mRootView;
        mTextView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public void init() {
        mEventBus.register(this);
    }

    public void uninit() {
        mEventBus.unregister(this);
        // При уничтожении страницы контроллер пересоздаётся,
        // поэтому нет нужды обнулять свойство menu.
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


    private void displaySentenceList(List<SentencePOJO> sentencePOJOList) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();

        for (SentencePOJO aSentencePOJO : sentencePOJOList) {

            if (aSentencePOJO.isNewParagraph()) {
                spannableStringBuilder.append("\n");
                spannableStringBuilder.append("  ");
            }

            SentenceSpan sentenceSpan = mSpansCreator.wrapSentenceToSpan(aSentencePOJO);

            /*sentenceSpan.setClickListener(() -> {
                onSentenceClicked(aSentencePOJO);
            });*/

            Spannable spannable = wrapSpanToSpannable(aSentencePOJO, sentenceSpan);

            spannableStringBuilder.append(spannable);

            spannableStringBuilder.append(" ");
        }

        mTextView.setText(spannableStringBuilder);

        mEventBus.post(new TextDisplayedEvent());
    }

    private Spannable wrapSpanToSpannable(SentencePOJO aSentencePOJO, SentenceSpan sentenceSpan) {
        Spannable spannable = new SpannableString(aSentencePOJO.getText());
        spannable.setSpan(sentenceSpan, 0, spannable.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        return spannable;
    }

    /*private SentenceSpan prepareSpanForSentence(SentencePOJO sentence) {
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

    private SentenceSpan createUnassignedSpan(SentencePOJO sentence) {
        return new UnassignedSpan(mContext, sentence);
    }

    private SentenceSpan createAssignedSpan(SentencePOJO sentence) {
        return new AssignedSpan(mContext, sentence);
    }

    private SentenceSpan createVocalizedSpan(SentencePOJO sentence) {
        return new VocalizedSpan(mContext, sentence);
    }

    private SentenceSpan createSavedSpan(SentencePOJO sentence) {
        return new SavedSpan(mContext, sentence);
    }
*/

    /*private Spannable wrapSpanToSpannable(SentencePOJO sentence, SentenceSpan sentenceSpan) {
        Spannable spannable = new SpannableString(sentence.getText());
        spannable.setSpan(sentenceSpan, 0, spannable.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        return spannable;
    }*/


    private void onSentenceClicked(SentencePOJO sentencePOJO) {
        mEventBus.post(new SentenceClickedEvent(sentencePOJO));
    }
}


