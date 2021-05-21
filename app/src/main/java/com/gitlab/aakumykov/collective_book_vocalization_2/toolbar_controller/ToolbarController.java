package com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller;

import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.eSentenceMode;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle.ActivityStopedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle.MenuCreatedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.player.PlayCompleteEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.player.PlayErrorEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.player.PlayPausedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.player.PlayStartedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.MultipleSentenceSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.NoneSentencesSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.OneSentenceSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.CharacterToolbarButtonClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.PlayToolbarButtonClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.RecordToolbarButtonClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.ToolbarButtonClickedEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

public class ToolbarController {

    private static final String TAG = ToolbarController.class.getSimpleName();
    private Menu mMenu;
    private final EventBus mEventBus;
    /* Это событие приходит раньше, чем создаётся меню, поэтому
    приходится сохранять его здесь до соответствующего момента.*/
    private SentenceSelectionEvent mStoredSentenceSelectionEvent;


    public ToolbarController() {
        mEventBus = EventBus.getDefault();
        mEventBus.register(this);
    }


    @Subscribe
    public void onToolbarButtonClicked(ToolbarButtonClickedEvent event) {

        int itemId = event.getItemId();

        if (R.id.actionArtist == itemId) {
            mEventBus.post(new CharacterToolbarButtonClickedEvent());
        }
        else if (R.id.actionRecord == itemId) {
            mEventBus.post(new RecordToolbarButtonClickedEvent());
        }
        else if (R.id.actionPlay == itemId) {
            mEventBus.post(new PlayToolbarButtonClickedEvent());
        }
        else {
            Log.e(TAG, "Неизвестный id элемента меню: "+itemId);
        }

    }

    @Subscribe
    public void onViewStopped(ActivityStopedEvent activityStopedEvent) {
        mEventBus.unregister(this);
        mMenu = null;
    }

    @Subscribe
    public void onMenuCreated(MenuCreatedEvent menuCreatedEvent) {
        mMenu = menuCreatedEvent.getMenu();
        applySentenceSelectionMenuMode();
    }

    @Subscribe(sticky = true)
    public void OnSentenceSelected(SentenceSelectionEvent sentenceSelectionEvent) {
        mStoredSentenceSelectionEvent = sentenceSelectionEvent;
        applySentenceSelectionMenuMode();
    }


    // Воспроизведение озвучки предложений
    @Subscribe
    public void onPlayStartEvent(PlayStartedEvent event) {
        setMenuItemIcon(R.id.actionPlay, R.drawable.ic_menu_pause);

        /*MenuItem menuItem = findMenuItem(R.id.actionPlay);
        if (null != menuItem)
            menuItem.setActionView(R.layout.ic_menu_play);*/
    }

    @Subscribe
    public void onPlayPausedEvent(PlayPausedEvent event) {
        setMenuItemIcon(R.id.actionPlay, R.drawable.ic_menu_play);
    }

    @Subscribe
    public void onPlayCompleteEvent(PlayCompleteEvent event) {
        setMenuItemIcon(R.id.actionPlay, R.drawable.ic_menu_play);
    }

    @Subscribe
    public void onPlayErrorEvent(PlayErrorEvent event) {
        setMenuItemIcon(R.id.actionPlay, R.drawable.ic_menu_play);
    }



    private void applySentenceSelectionMenuMode() {
        if (null == mMenu)
            return;

        if (null == mStoredSentenceSelectionEvent)
            return;

        if (mStoredSentenceSelectionEvent instanceof NoneSentencesSelectionEvent) {
            onNoneSentencesSelected();
        }
        else if (mStoredSentenceSelectionEvent instanceof OneSentenceSelectionEvent) {
            onOneSentenceSelected(mStoredSentenceSelectionEvent);
        }
        else if (mStoredSentenceSelectionEvent instanceof MultipleSentenceSelectionEvent) {
            onMultipleSentencesSelectedEvent(mStoredSentenceSelectionEvent);
        }
        else {
            throw new IllegalArgumentException("Неизвестное событие: "+ mStoredSentenceSelectionEvent);
        }
    }

    private void onNoneSentencesSelected() {
        disableArtistButton();
        disableRecordButton();
        disablePlayButton();
    }

    private void onOneSentenceSelected(SentenceSelectionEvent sentenceSelectionEvent) {

        eSentenceMode sentenceMode = ((OneSentenceSelectionEvent) sentenceSelectionEvent).getSentenceMode();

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

    private void onMultipleSentencesSelectedEvent(SentenceSelectionEvent sentenceSelectionEvent) {
        MultipleSentenceSelectionEvent multipleSentenceSelectedEvent = (MultipleSentenceSelectionEvent) sentenceSelectionEvent;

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


    private void setMenuItemIcon(int itemId, int imageResourceId) {
        MenuItem menuItem = findMenuItem(itemId);
        if (null != menuItem)
            menuItem.setIcon(imageResourceId);
    }
}
