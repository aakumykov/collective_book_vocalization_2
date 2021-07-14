package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.toolbar_controller;

import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleObserver;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.eSentenceMode;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.MultipleSentenceSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.NoneSentencesSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.OneSentenceSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceSelectionEvent;

public class ToolbarController implements LifecycleObserver {

    private Menu mMenu;
    private MenuItem mArtistMenuItem;
    private MenuItem mRecordMenuItem;
    private MenuItem mPlayMenuItem;


    public void setMenu(@NonNull Menu menu) {
        mMenu = menu;

        mArtistMenuItem = mMenu.findItem(R.id.actionArtist);
        mRecordMenuItem = mMenu.findItem(R.id.actionRecord);
        mPlayMenuItem = mMenu.findItem(R.id.actionPlay);
    }


    public void processSentenceSelection(@NonNull SentenceSelectionEvent sentenceSelectionEvent) {

        if (sentenceSelectionEvent instanceof NoneSentencesSelectionEvent) {
            processNoneSentenceSelected();
        }
        else if (sentenceSelectionEvent instanceof OneSentenceSelectionEvent) {
            processOneSentenceSelection(sentenceSelectionEvent);
        }
        else if (sentenceSelectionEvent instanceof MultipleSentenceSelectionEvent) {
            processMultipleSentenceSelection(sentenceSelectionEvent);
        }
        else {
            throw new RuntimeException("Неизвестный тип объекта sentenceSelectionEvent");
        }
    }


    // Методы обработки выделения предложений
    private void processNoneSentenceSelected() {
        setInactiveToolbarMode();
    }

    private void processOneSentenceSelection(@NonNull SentenceSelectionEvent sentenceSelectionEvent) {
        applyOneSentenceSelectedMode( sentenceSelectionEvent.getSentenceMode() );
    }

    private void processMultipleSentenceSelection(@NonNull SentenceSelectionEvent sentenceSelectionEvent) {

        MultipleSentenceSelectionEvent multipleSentenceSelectionEvent =
                (MultipleSentenceSelectionEvent) sentenceSelectionEvent;

        eSentenceMode sentenceMode = multipleSentenceSelectionEvent.getSentenceMode();

        boolean isSimilarMode = !eSentenceMode.isMixedMode(sentenceMode);

        boolean isOneHero = sentenceMode.isSameCharacter();

        boolean isConsolidated = !sentenceMode.isSparsed();

        boolean isHeroAssigned = eSentenceMode.ASSIGNED.equals(sentenceMode) ||
                eSentenceMode.VOCALIZED.equals(sentenceMode) ||
                eSentenceMode.SAVED.equals(sentenceMode);

        if (isSimilarMode && isHeroAssigned && isOneHero && isConsolidated) {
            applyCanRecordMode(sentenceMode);
        }
        else {
            applyCanAssignMode(sentenceMode, isSimilarMode);
        }
    }

    private void applyCanRecordMode(eSentenceMode sentenceMode) {

        enableArtistButton();
        enableRecordButton();

        if (eSentenceMode.VOCALIZED.equals(sentenceMode) || eSentenceMode.SAVED.equals(sentenceMode))
            enablePlayButton();
        else
            disablePlayButton();
    }

    private void applyCanAssignMode(eSentenceMode sentenceMode, boolean isSimilarMode) {

        enableArtistButton();
        disableRecordButton();

        if (isSimilarMode && eSentenceMode.VOCALIZED.equals(sentenceMode)) {
            enablePlayButton();
        }
        else {
            disablePlayButton();
        }
    }

    private void applyOneSentenceSelectedMode(eSentenceMode sentenceMode) {

        switch (sentenceMode) {
            case UNASSIGNED:
                setUnassignedToolbarMode();
                break;
            case ASSIGNED:
                setAssignedToolbarMode();
                break;
            case VOCALIZED:
            case SAVED:
                setVocalizedToolbarMode();
                break;
            default:
                throw new RuntimeException("Неизвестное значение sentenceMode: "+sentenceMode);
        }
    }


    // Мутоды установки режимов меню
    private void setInactiveToolbarMode() {
        disableArtistButton();
        disableRecordButton();
        disablePlayButton();
    }

    private void setUnassignedToolbarMode() {
        enableArtistButton();
        disableRecordButton();
        disablePlayButton();
    }

    private void setAssignedToolbarMode() {
        enableArtistButton();
        enableRecordButton();
        disablePlayButton();
    }

    private void setVocalizedToolbarMode() {
        enableArtistButton();
        enableRecordButton();
        enablePlayButton();
    }


    // Методы деактивации кнопок
    private void disableArtistButton() {
        if (null != mArtistMenuItem)
            mArtistMenuItem.setEnabled(false);
    }

    private void disableRecordButton() {
        if (null != mRecordMenuItem)
            mRecordMenuItem.setEnabled(false);
    }

    private void disablePlayButton() {
        if (null != mPlayMenuItem)
            mPlayMenuItem.setEnabled(false);
    }


    // Методы активации кнопок
    private void enableArtistButton() {
        if (null != mArtistMenuItem)
            mArtistMenuItem.setEnabled(true);
    }

    private void enableRecordButton() {
        if (null != mRecordMenuItem)
            mRecordMenuItem.setEnabled(true);
    }

    private void enablePlayButton() {
        if (null != mPlayMenuItem)
            mPlayMenuItem.setEnabled(true);
    }
}
