package com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller;

import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.eSentenceMode;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle.ActivityStopedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle.MenuCreatedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.MultipleSentenceSelectedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.NoneSentencesSelectedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.OneSentenceSelectedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceSelectedEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

public class ToolbarController {

    private static final String TAG = ToolbarController.class.getSimpleName();
    private Menu mMenu;
    EventBus mEventBus;
    private Menu mTheMenu;

    public ToolbarController() {
        mEventBus = EventBus.getDefault();
        mEventBus.register(this);
    }

    @Subscribe
    public void onViewStopped(ActivityStopedEvent activityStopedEvent) {
        mEventBus.unregister(this);
        mMenu = null;
    }

    @Subscribe
    public void onMenuCreated(MenuCreatedEvent menuCreatedEvent) {
        mTheMenu = menuCreatedEvent.getMenu();
        mMenu = menuCreatedEvent.getMenu();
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
                setUnassignedMenuMode();
                break;
            case ASSIGNED:
                setAssignedMenuMode();
                break;
            case VOCALIZED:
            case SAVED:
                setVocalizedMenuMode();
                break;
            default:
                throw new IllegalArgumentException("Неизвестное значение eSentenceMode: "+sentenceMode);
        }
    }

    private void onMultipleSentencesSelectedEvent(SentenceSelectedEvent sentenceSelectedEvent) {
        MultipleSentenceSelectedEvent multipleSentenceSelectedEvent = (MultipleSentenceSelectedEvent) sentenceSelectedEvent;

        boolean isSimilarMode = multipleSentenceSelectedEvent.isSimilarMode();
        eSentenceMode sentenceMode = multipleSentenceSelectedEvent.getSentenceMode();

        if (isSimilarMode)
            setSimilarModeMenu(sentenceMode);
        else
            setMixedModeMenu(sentenceMode);
    }

    private void setSimilarModeMenu(eSentenceMode sentenceMode) {
        switch (sentenceMode) {
            case UNASSIGNED:
                setUnassignedMenuMode();
                break;
            case ASSIGNED:
                setAssignedMenuMode();
                break;
            case VOCALIZED:
            case SAVED:
                setVocalizedMenuMode();
                break;
            default:
                throw new IllegalArgumentException("Неизвестное значение sentenceMode: "+sentenceMode);
        }
    }

    private void setMixedModeMenu(eSentenceMode sentenceMode) {
        setUnassignedMenuMode();
    }

    private void setVocalizedMenuMode() {
        enableArtistButton();
        enableRecordButton();
        enablePlayButton();
    }

    private void setAssignedMenuMode() {
        enableArtistButton();
        enableRecordButton();
        disablePlayButton();
    }

    private void setUnassignedMenuMode() {
        enableArtistButton();
        disableRecordButton();
        disablePlayButton();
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

    private void enableButton(int menuItemId) {
        MenuItem menuItem = findMenuItem(menuItemId);
        if (null != menuItem)
            menuItem.setEnabled(true);
    }
    private void disableButton(int menuItemId) {
        MenuItem menuItem = findMenuItem(menuItemId);
        if (null != menuItem)
            menuItem.setEnabled(false);
    }

    @Nullable
    private MenuItem findMenuItem(int menuItemId) {
        return (null != mMenu) ? mMenu.findItem(menuItemId) : null;
    }

}
