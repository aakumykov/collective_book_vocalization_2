package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleObserver;

import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.MultipleSentenceSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.NoneSentencesSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.OneSentenceSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceSelectionEvent;

public class SelectionProcessor implements LifecycleObserver {

    private final iToolbarController mToolbarController;


    public SelectionProcessor(iToolbarController toolbarController) {
        mToolbarController = toolbarController;
    }


    public void processSelectionChange(@NonNull SentenceSelectionEvent sentenceSelectionEvent) {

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


    private void processNoneSentenceSelected() {
        mToolbarController.setInactiveMode();
    }

    private void processOneSentenceSelection(@NonNull SentenceSelectionEvent sentenceSelectionEvent) {

        eSentenceMode sentenceMode = sentenceSelectionEvent.getSentenceMode();

        switch (sentenceMode) {
            case UNASSIGNED:
                mToolbarController.setUnassignedMode();
                break;
            case ASSIGNED:
                mToolbarController.setAssignedMode();
                break;
            case VOCALIZED:
            case SAVED:
                mToolbarController.setVocalizedMode();
                break;
            default:
                throw new RuntimeException("Неизвестное значение sentenceMode: "+sentenceMode);
        }
    }

    private void processMultipleSentenceSelection(@NonNull SentenceSelectionEvent sentenceSelectionEvent) {
        Log.d("","");
    }

}
