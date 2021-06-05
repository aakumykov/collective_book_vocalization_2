package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;

import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.MultipleSentenceSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.NoneSentencesSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.OneSentenceSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceSelectionEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

public class SelectionProcessor implements LifecycleObserver {

    private final iToolbarController mToolbarController;
    private final EventBus mEventBus;

    public SelectionProcessor(iToolbarController toolbarController) {
        mToolbarController = toolbarController;
        mEventBus = EventBus.getDefault();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private void onStart() {
        mEventBus.register(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private void onStop() {
        mEventBus.unregister(this);
    }


    @Subscribe
    public void processSelection(@NonNull SentenceSelectionEvent sentenceSelectionEvent) {

        if (sentenceSelectionEvent instanceof NoneSentencesSelectionEvent) {
            processNoneSentenceSelected(sentenceSelectionEvent);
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


    private void processNoneSentenceSelected(@NonNull SentenceSelectionEvent sentenceSelectionEvent) {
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

    }

}
