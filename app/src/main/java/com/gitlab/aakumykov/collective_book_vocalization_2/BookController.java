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

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

public class BookController implements LifecycleObserver {

    private static final String TAG = BookController.class.getSimpleName();

    private final Context mAppContext;
    private final iBooksRepository mBooksRepository;

    private final String mBookId;

    private final MutableLiveData<ProgressMsg> mProgressMessageLiveData;
    private final MutableLiveData<ErrorMsg> mErrorMessageLiveData;
    private final MutableLiveData<BookWithNestedObjects> mBookLiveData;


    public BookController(@NonNull Context appContext) {

        mBookId = "book1";

        mAppContext = appContext;

        mErrorMessageLiveData = new MutableLiveData<>();
        mProgressMessageLiveData = new MutableLiveData<>();
        mBookLiveData = new MutableLiveData<>();

        mBooksRepository = BooksRepository.getInstance();
    }


    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private void onStart() {

        if (mBooksRepository.hasBook(mBookId))
            displayBook(mBookId);
        else
            loadBookFromResource(mBookId, () -> displayBook(mBookId));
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
        return (LiveData<ProgressMsg>) mProgressMessageLiveData;
    }

    public LiveData<ErrorMsg> getErrorMessageLiveData() {
        return (LiveData<ErrorMsg>) mErrorMessageLiveData;
    }

    public LiveData<BookWithNestedObjects> getBookLiveData() {
        return (LiveData<BookWithNestedObjects>) mBookLiveData;
    }
}
