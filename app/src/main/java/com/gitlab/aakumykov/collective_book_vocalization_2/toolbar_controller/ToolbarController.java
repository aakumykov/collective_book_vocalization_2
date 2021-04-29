package com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller;

import android.util.Log;
import android.view.Menu;

import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.MultipleSentenceSelectedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.NoneSentenceSelectedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.OneSentenceSelectedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceSelectedEvent;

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
        if (sentenceSelectedEvent instanceof NoneSentenceSelectedEvent) {
            Log.d(TAG, "1");
        }
        else if (sentenceSelectedEvent instanceof OneSentenceSelectedEvent) {
            Log.d(TAG, "2");
        }
        else if (sentenceSelectedEvent instanceof MultipleSentenceSelectedEvent) {
            Log.d(TAG, "3");
        }
        else {
            throw new IllegalArgumentException("Неизвестное событие: "+sentenceSelectedEvent);
        }
    }
}
