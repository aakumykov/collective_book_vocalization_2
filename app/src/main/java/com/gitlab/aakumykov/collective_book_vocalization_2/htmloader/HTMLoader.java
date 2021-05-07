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

    public static void getPage(long timeout) {

        new Thread(() -> {

            try {
                sEventBus.postSticky(new HTMLoaderProgressEvent());
                TimeUnit.SECONDS.sleep(timeout);

                sEventBus.removeStickyEvent(HTMLoaderProgressEvent.class);
                sEventBus.postSticky(new HTMLoaderSuccessEvent("Успех"));
            }
            catch (InterruptedException e) {
                sEventBus.removeStickyEvent(HTMLoaderProgressEvent.class);
                sEventBus.postSticky(new HTMLoaderErrorEvent(e.getMessage()));
                Log.e(TAG, e.getMessage(), e);
            }

        }).start();
    }

    public static void clearEvents() {
        sEventBus.removeStickyEvent(HTMLoaderSuccessEvent.class);
        sEventBus.removeStickyEvent(HTMLoaderErrorEvent.class);
        sEventBus.removeStickyEvent(HTMLoaderProgressEvent.class);
    }
}
