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

import com.gitlab.aakumykov.collective_book_vocalization_2.BookLoadedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.eSentenceMode;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.spans.UnassignedSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.MultipleSentenceSelected;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.NoneSentenceSelected;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.OneSentenceSelected;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class TextController implements iTextController {

    private interface iTextProcessedCallback {
        void onTextProcessed();
    }

    private List<Sentence> mSentenceList = new ArrayList<>();
    private List<Sentence> mSelectedSentenceList = new ArrayList<>();

    private View mRootView;
    private TextView mTextView;
    private Context mContext;
    private EventBus mEventBus = EventBus.getDefault();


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

    @Override
    public void unbindViews() {
        mRootView = null;
        mTextView = null;
        mContext = null;
    }

    @Override
    public void setText(List<Sentence> sentenceList) {
        storeText(sentenceList);
        processText(() -> EventBus.getDefault().post(new BookLoadedEvent()));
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


    private void storeText(List<Sentence> sentenceList) {
        mSentenceList.clear();
        mSentenceList.addAll(sentenceList);
    }

    private void processText(iTextProcessedCallback textProcessedCallback) {

        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();

        for (Sentence aSentence : mSentenceList) {

            if (aSentence.isNewParagraph())
                spannableStringBuilder.append("\n");

            Spannable spannable = wrapTextToSpannable(aSentence);

            spannableStringBuilder.append(spannable);

            spannableStringBuilder.append(" ");
        }

        mTextView.setText(spannableStringBuilder);

        textProcessedCallback.onTextProcessed();
    }

    private Spannable wrapTextToSpannable(Sentence sentence) {
        eSentenceMode sentenceMode = sentence.getMode();
        switch (sentenceMode) {
            case ASSIGNED:
                return createAssignedSpannable(sentence);
            case VOCALIZED:
                return createVocalizedSpannable(sentence);
            case SAVED:
                return createSavedSpannable(sentence);
            default:
                return createUnassignedSpannable(sentence);
        }
    }

    private Spannable createUnassignedSpannable(Sentence sentence) {

        Spannable spannable = new SpannableString(sentence.getText());

        int fgColorId = ResourcesCompat.getColor(mContext.getResources(), R.color.unassigned_sentence_fg, null);
        int bgColorId = ResourcesCompat.getColor(mContext.getResources(), R.color.unassigned_sentence_bg, null);

        UnassignedSpan unassignedSpan = new UnassignedSpan(fgColorId, bgColorId);

        unassignedSpan.setClickListener(v -> {
            onSentenceClicked(sentence);
        });

        spannable.setSpan(unassignedSpan, 0, spannable.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

        return spannable;
    }

    private Spannable createAssignedSpannable(Sentence sentence) {
        return null;
    }

    private Spannable createVocalizedSpannable(Sentence sentence) {
        return null;
    }

    private Spannable createSavedSpannable(Sentence sentence) {
        return null;
    }


    private void onSentenceClicked(Sentence sentence) {

        if (sentence.isSelected()) {
            sentence.setSelected(false);
            removeSentenceFromSelectedList(sentence);
        }
        else {
            sentence.setSelected(true);
            addSentenceToSelectedList(sentence);
        }

        processText(this::sendSentenceSelectionEvent);
    }

    private void sendSentenceSelectionEvent() {
        int count = mSelectedSentenceList.size();

        switch (count) {
            case 0:
                sendNoSelectedEvent();
                break;
            case 1:
                sendOneSelectedEvent();
                break;
            default:
                sendMultipleSelectedEvent();
        }
    }

    private void sendNoSelectedEvent() {
        mEventBus.post(new NoneSentenceSelected());
    }

    private void sendOneSelectedEvent() {
        Sentence sentence = getSingleSelectedSentence();

        mEventBus.post(new OneSentenceSelected(
                getSingleSelectedSentence()
        ));
    }

    private void sendMultipleSelectedEvent() {
        List<Sentence> sentenceList = getSelectedSentenceList();
        List<eSentenceMode> sentenceModeList = new ArrayList<>();

        sentenceList.stream().forEach(new Consumer<Sentence>() {
            @Override
            public void accept(Sentence sentence) {
                sentenceModeList.add(sentence.getMode());
            }
        });

        Stream<eSentenceMode> sentenceModeStream = sentenceModeList.stream().distinct();
        if (1 == sentenceModeStream.count())
            mEventBus.post(new MultipleSentenceSelected(
                    sentenceList,
                    sentenceList.get(0).getMode(),
                    true
            ));
        else
            mEventBus.post(new MultipleSentenceSelected(
                    sentenceList,
                    null,
                    false
            ));
    }




    private void addSentenceToSelectedList(Sentence sentence) {
        int index = mSelectedSentenceList.indexOf(sentence);
        if (-1 == index)
            mSelectedSentenceList.add(sentence);
    }

    private void removeSentenceFromSelectedList(Sentence sentence) {
        mSelectedSentenceList.remove(sentence);
        // TODO: убрать эксперимент
        mSelectedSentenceList.remove(sentence);
    }

    private Sentence getSingleSelectedSentence() {
        return mSelectedSentenceList.get(0);
    }

    private List<Sentence> getSelectedSentenceList() {
        return new ArrayList<>(mSelectedSentenceList);
    }
}
