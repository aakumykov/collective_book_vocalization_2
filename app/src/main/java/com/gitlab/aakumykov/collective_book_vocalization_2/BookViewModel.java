package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;

import com.gitlab.aakumykov.collective_book_vocalization_2.character_assign_dialogue.CharacterSelectedEvent;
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

public class BookViewModel extends AndroidViewModel implements LifecycleObserver {

    private static final String TAG = BookViewModel.class.getSimpleName();

    @SuppressLint("StaticFieldLeak")
    private final Context mAppContext;

    private String mCurrentBookId;
    private BookWithNestedObjects mCurrentBookWithNestedObjects;

    private final EventBus mEventBus = EventBus.getDefault();
    private final iBooksRepository mBooksRepository = BooksRepository.getInstance();
    private final List<Sentence> mSelectedSentenceList = new ArrayList<>();

    private final MutableLiveData<ProgressMsg> mProgressMessageLiveData = new MutableLiveData<>();
    private final MutableLiveData<ErrorMsg> mErrorMessageLiveData = new MutableLiveData<>();
    private final MutableLiveData<BookWithNestedObjects> mBookLiveData = new MutableLiveData<>();
    private final MutableLiveData<SentenceSelectionEvent> mSentenceSelectionLiveData = new MutableLiveData<>();

    private interface iBookLoadedCallback {
        void onBookLoaded();
    }


    public BookViewModel(@NonNull Application application) {
        super(application);

        mAppContext = application.getApplicationContext();
    }


    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private void onStart() {

        mEventBus.register(this);

        if (null != mCurrentBookWithNestedObjects) {
            displayCurrentBook();
        }
        else {
            if (mBooksRepository.hasBook(mCurrentBookId))
                readBookFromRepository(mCurrentBookId, this::displayCurrentBook);
            else
                loadBookFromResource(mCurrentBookId, this::displayCurrentBook);
        }
    }


    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private void onStop() {
        mEventBus.unregister(this);
    }


    @Subscribe
    public void onSentenceClicked(SentenceClickedEvent sentenceClickedEvent) {

        Sentence sentence = sentenceClickedEvent.getSentence();

        if (sentence.isSelected())
            clearSentenceSelection(sentence);
        else
            addSentenceSelection(sentence);

        mSentenceSelectionLiveData.postValue(
                detectSelectionEvent()
        );
    }

    @Subscribe
    public void onCharacterSelectedEvent(CharacterSelectedEvent characterSelectedEvent) {

        Character character = characterSelectedEvent.getCharacter();

        Sentence sentence = mSelectedSentenceList.get(0);
        sentence.assignCharacter(character);

        clearSentenceSelection(sentence);

//        mSentenceSelectionLiveData.postValue(new NoneSentencesSelectionEvent());

        mBookLiveData.postValue(mCurrentBookWithNestedObjects);
    }



    // Публичные методы
    public void setBookId(@NonNull String bookId) {
        mCurrentBookId = bookId;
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


    // Частные методы
    private void displayCurrentBook() {
        mBookLiveData.postValue(mCurrentBookWithNestedObjects);
    }

    private void readBookFromRepository(String bookId, iBookLoadedCallback bookLoadedCallback) {

        sendProgressMsg(new ProgressMsg(R.string.loading_book));

        mCurrentBookWithNestedObjects = mBooksRepository.getBookWithNestedObjects(bookId);
        if (null == mCurrentBookWithNestedObjects) {
            sendErrorMsg(new ErrorMsg(R.string.error_loading_book));
            return;
        }

        bookLoadedCallback.onBookLoaded();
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

    private void sendErrorMsg(ErrorMsg errorMsg) {
        mErrorMessageLiveData.postValue(errorMsg);
    }

    private void sendProgressMsg(ProgressMsg progressMsg) {
        mProgressMessageLiveData.postValue(progressMsg);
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
            eSentenceMode collectiveSentenceMode = detectCollectiveSentenceMode();

            return new MultipleSentenceSelectionEvent(
                    collectiveSentenceMode,
                    eSentenceMode.isMixedMode(collectiveSentenceMode)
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


    private void addSentenceSelection(@NonNull Sentence sentence) {
        sentence.setSelected(true);
        mSelectedSentenceList.add(sentence);
    }

    private void clearSentenceSelection(@NonNull Sentence sentence) {
        sentence.setSelected(false);
        mSelectedSentenceList.remove(sentence);
    }
}
