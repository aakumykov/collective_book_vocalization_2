package com.gitlab.aakumykov.collective_book_vocalization_2.htmloader;

import android.util.Log;

import org.greenrobot.eventbus.EventBus;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

import rx.Observable;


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
    
    /*public static Observable<String> getHTML(String url) {

        return Observable.fromCallable(new Callable<String>() {
            @Override
            public String call() throws Exception {

                new Thread(() -> {



                }).start();

            }
        });
    }*/

    public static void getHTML(String url) {

        new Observable.fromCallable(new Callable<String>() {
            @Override
            public String call() throws Exception {
                return null;
            }
        })
    }

    public static void clearEvents() {
        sEventBus.removeStickyEvent(HTMLoaderSuccessEvent.class);
        sEventBus.removeStickyEvent(HTMLoaderErrorEvent.class);
        sEventBus.removeStickyEvent(HTMLoaderProgressEvent.class);
    }
}
