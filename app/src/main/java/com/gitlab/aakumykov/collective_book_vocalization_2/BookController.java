package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;

import com.gitlab.aakumykov.collective_book_vocalization_2.repository.BooksRepository;
import com.gitlab.aakumykov.collective_book_vocalization_2.repository.iBooksRepository;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.MultipleSentenceSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.NoneSentencesSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.OneSentenceSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceSelectionEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class BookController implements LifecycleObserver {

    private static final String TAG = BookController.class.getSimpleName();

    private final Context mAppContext;

    private final EventBus mEventBus;

    private final iBooksRepository mBooksRepository;

    private final String mBookId;

    private final List<Sentence> mSelectedSentenceList;

    private final MutableLiveData<ProgressMsg> mProgressMessageLiveData;
    private final MutableLiveData<ErrorMsg> mErrorMessageLiveData;
    private final MutableLiveData<BookWithNestedObjects> mBookLiveData;
    private final MutableLiveData<SentenceSelectionEvent> mSentenceSelectionLiveData;


    public BookController(@NonNull Context appContext) {

        mAppContext = appContext;

        mEventBus = EventBus.getDefault();

        mBookId = "book1";
        mSelectedSentenceList = new ArrayList<>();
        mBooksRepository = BooksRepository.getInstance();

        mErrorMessageLiveData = new MutableLiveData<>();
        mProgressMessageLiveData = new MutableLiveData<>();
        mBookLiveData = new MutableLiveData<>();
        mSentenceSelectionLiveData = new MutableLiveData<>();
    }


    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private void onStart() {

        mEventBus.register(this);

        if (mBooksRepository.hasBook(mBookId))
            displayBook(mBookId);
        else
            loadBookFromResource(mBookId, () -> displayBook(mBookId));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private void onStop() {
        mEventBus.unregister(this);
    }


    @Subscribe
    public void onSentenceClicked(SentenceClickedEvent sentenceClickedEvent) {

        Sentence sentence = sentenceClickedEvent.getSentence();

        if (sentence.isSelected()) {
            sentence.setSelected(false);
            mSelectedSentenceList.remove(sentence);
        }
        else {
            sentence.setSelected(true);
            mSelectedSentenceList.add(sentence);
        }


        mSentenceSelectionLiveData.postValue(detectSelectionEvent());
    }

    private SentenceSelectionEvent detectSelectionEvent() {

        int selectedItemsCount = mSelectedSentenceList.size();

        if (0 == selectedItemsCount) {
            return new NoneSentencesSelectionEvent();
        }
        else if (1 == selectedItemsCount) {
            return new OneSentenceSelectionEvent(mSelectedSentenceList.get(0).getSentenceMode());
        }
        else {
            return new MultipleSentenceSelectionEvent(
                    detectCollectiveSentenceMode()
            );
        }
    }

    private eSentenceMode detectCollectiveSentenceMode() {

        List<eSentenceMode> sentenceModeList = mSelectedSentenceList
                .stream()
                .distinct()
                .map(new Function<Sentence, eSentenceMode>() {
                    @Override
                    public eSentenceMode apply(Sentence sentence) {
                        return sentence.getSentenceMode();
                    }
                })
                .collect(Collectors.toList());

        return (1 == sentenceModeList.size()) ?
                sentenceModeList.get(0) :
                eSentenceMode.MIXED_MODE;
    }


    private interface iBookLoadedCallback {
        void onBookLoaded();
    }

    private void loadBookFromResource(@NonNull String mBookId, iBookLoadedCallback bookLoadedCallback) {

        Log.d(TAG, "loadBookFromResource()");

        sendProgressMsg(new ProgressMsg(R.string.loading_book));

        @Nullable
        String bookText = RawTextLoader.readTextFromResource(mAppContext, R.raw.book1);

        if (null == bookText) {
            sendErrorMsg(new ErrorMsg(R.string.error_loading_book));
            return;
        }

        List<Sentence> sentenceList = TextProcessor.splitTextToSentences(bookText, mBookId);

        if (0 == sentenceList.size()) {
            sendErrorMsg(new ErrorMsg(R.string.error_loading_book));
            return;
        }


        Book book = new Book(mBookId, sentenceList.get(0).getText());
        book.setSentenceList(sentenceList);

        mBooksRepository.addBook(book);

        bookLoadedCallback.onBookLoaded();
    }

    private void displayBook(@NonNull String mBookId) {

        Log.d(TAG, "displayBook()");

        sendProgressMsg(new ProgressMsg(R.string.loading_book));

        BookWithNestedObjects bookWithNestedObjects = mBooksRepository.getBookWithNestedObjects(mBookId);
        if (null == bookWithNestedObjects) {
            sendErrorMsg(new ErrorMsg(R.string.error_loading_book));
            return;
        }

        mBookLiveData.postValue(bookWithNestedObjects);
    }


    private void sendErrorMsg(ErrorMsg errorMsg) {
        mErrorMessageLiveData.postValue(errorMsg);
    }

    private void sendProgressMsg(ProgressMsg progressMsg) {
        mProgressMessageLiveData.postValue(progressMsg);
    }


    public LiveData<ProgressMsg> getProgressMessageLiveData() {
        return mProgressMessageLiveData;
    }

    public LiveData<ErrorMsg> getErrorMessageLiveData() {
        return mErrorMessageLiveData;
    }

    public LiveData<BookWithNestedObjects> getBookLiveData() {
        return mBookLiveData;
    }

    public LiveData<SentenceSelectionEvent> getSentenceSelectionLiveData() {
        return mSentenceSelectionLiveData;
    }

}
