package com.gitlab.aakumykov.collective_book_vocalization_2.htmloader;

import android.util.Log;

import org.greenrobot.eventbus.EventBus;

import java.util.concurrent.TimeUnit;

public class HTMLoader {

    private static final String TAG = HTMLoader.class.getSimpleName();
    private static final EventBus sEventBus;

    static {
        sEventBus = EventBus.getDefault();
    }

    public static void getPage(String s) {
        sEventBus.post(new HTMLoaderProgressEvent());

        new Thread(() -> {

            try {
                TimeUnit.SECONDS.sleep(1);
                sEventBus.post(new HTMLoaderSuccessEvent("Успех"));
            }
            catch (InterruptedException e) {
                sEventBus.post(new HTMLoaderErrorEvent(e.getMessage()));
                Log.e(TAG, e.getMessage(), e);
            }

        }).start();
    }
}
