package com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller;

import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.eSentenceMode;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.MultipleSentenceSelectedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.NoneSentencesSelectedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.OneSentenceSelectedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceSelectedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.ArtistButtonEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.PlayButtonEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.RecordButtonEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

public class ToolbarController implements iToolbarController {

    private static final String TAG = ToolbarController.class.getSimpleName();
    private Menu mMenu;

    public ToolbarController() {

    }

    @Override
    public void bindMenu(Menu menu) {
        mMenu = menu;
        EventBus.getDefault().register(this);
    }

    @Override
    public void unbindViews() {
        mMenu = null;
        EventBus.getDefault().unregister(this);
    }


    @Subscribe
    public void OnSentenceSelected(SentenceSelectedEvent sentenceSelectedEvent) {
        if (sentenceSelectedEvent instanceof NoneSentencesSelectedEvent) {
            onNoneSentencesSelected();
        }
        else if (sentenceSelectedEvent instanceof OneSentenceSelectedEvent) {
            onOneSentenceSelected(sentenceSelectedEvent);
        }
        else if (sentenceSelectedEvent instanceof MultipleSentenceSelectedEvent) {
            onMultipleSentencesSelectedEvent(sentenceSelectedEvent);
        }
        else {
            throw new IllegalArgumentException("Неизвестное событие: "+sentenceSelectedEvent);
        }
    }

    private void onNoneSentencesSelected() {
        disableArtistButton();
        disableRecordButton();
        disablePlayButton();
    }

    private void onOneSentenceSelected(SentenceSelectedEvent sentenceSelectedEvent) {
        OneSentenceSelectedEvent oneSentenceSelectedEvent = (OneSentenceSelectedEvent) sentenceSelectedEvent;
        eSentenceMode sentenceMode = oneSentenceSelectedEvent.getMode();
        switch (sentenceMode) {
            case UNASSIGNED:
                enableArtistButton();
                disableRecordButton();
                disablePlayButton();
                break;
            case ASSIGNED:
                enableArtistButton();
                enableRecordButton();
                disablePlayButton();
                break;
            case VOCALIZED:
            case SAVED:
                enableArtistButton();
                enableRecordButton();
                enablePlayButton();
                break;
            default:
                throw new IllegalArgumentException("Неизвестное значение eSentenceMode: "+sentenceMode);
        }
    }

    private void onMultipleSentencesSelectedEvent(SentenceSelectedEvent sentenceSelectedEvent) {
        MultipleSentenceSelectedEvent multipleSentenceSelectedEvent = (MultipleSentenceSelectedEvent) sentenceSelectedEvent;

    }


    private void disableArtistButton() {
        disableButton(R.id.actionArtist);
    }

    private void disableRecordButton() {
        disableButton(R.id.actionRecord);
    }

    private void disablePlayButton() {
        disableButton(R.id.actionPlay);
    }

    private void enableArtistButton() {
        enableButton(R.id.actionArtist);
    }

    private void enableRecordButton() {
        enableButton(R.id.actionRecord);
    }

    private void enablePlayButton() {
        enableButton(R.id.actionPlay);
    }

    private void disableButton(int menuItemId) {
        MenuItem menuItem = findMenuItem(menuItemId);
        if (null != menuItem)
            menuItem.setEnabled(false);
    }

    private void enableButton(int menuItemId) {
        MenuItem menuItem = findMenuItem(menuItemId);
        if (null != menuItem)
            menuItem.setEnabled(true);
    }

    @Nullable
    private MenuItem findMenuItem(int menuItemId) {
        return (null != mMenu) ? mMenu.findItem(menuItemId) : null;
    }


    @Subscribe
    public void onArtistButtonClicked(ArtistButtonEvent artistButtonEvent) {
        Log.d(TAG, "1");
    }

    @Subscribe
    public void onRecordButtonClicked(RecordButtonEvent recordButtonEvent) {
        Log.d(TAG, "2");
    }

    @Subscribe
    public void onPlayButtonClicked(PlayButtonEvent playButtonEvent) {
        Log.d(TAG, "3");
    }

}
