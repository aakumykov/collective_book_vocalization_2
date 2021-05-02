package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.content.Context;

import com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle.ActivityStartedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle.ActivityStopedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.progress.ErrorEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.progress.ProgressEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.TextLoadedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.ArtistButtonEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.PlayButtonEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.RecordButtonEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

import java.util.ArrayList;
import java.util.List;

public class MainPresenter {

    private static final String TAG = MainPresenter.class.getSimpleName();
    private Context mAppContext;
    private EventBus mEventBus;
    private List<Sentence> mSentenceList;


    public MainPresenter(Context applicationContext) {
        mAppContext = applicationContext;
        mSentenceList = new ArrayList<>();

        initEventBus();
    }

    public void initEventBus() {
        mEventBus = EventBus.getDefault();
        mEventBus.register(this);
    }


    @Subscribe
    public void onViewStarted(ActivityStartedEvent activityStartedEvent) {
        if (!mSentenceList.isEmpty())
            continueWork();
        else
            startWork();
    }

    @Subscribe
    public void onViewStopped(ActivityStopedEvent activityStopedEvent) {
        EventBus.getDefault().unregister(this);
        mAppContext = null;
    }


    @Subscribe
    public void onArtistButtonClicked(ArtistButtonEvent artistButtonEvent) {

    }

    @Subscribe
    public void onRecordButtonClicked(RecordButtonEvent recordButtonEvent) {

    }

    @Subscribe
    public void onPlayButtonClicked(PlayButtonEvent playButtonEvent) {

    }


    private void startWork() {
        mEventBus.post(new ProgressEvent(R.string.loading_book));

        String bookText = RawBookLoader.readBookFromResource(mAppContext, R.raw.book1);
        if (null == bookText) {
            String errorMsg = mAppContext.getString(R.string.error_loading_book);
            mEventBus.post(new ErrorEvent(errorMsg));
            return;
        }

        mSentenceList = TextProcessor.splitTextToSentences(bookText);

        mEventBus.post(new TextLoadedEvent(mSentenceList));
    }

    private void continueWork() {
        mEventBus.post(new TextLoadedEvent(mSentenceList));
    }

}
