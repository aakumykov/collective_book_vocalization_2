package com.gitlab.aakumykov.collective_book_vocalization_2.book_show;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;

import com.gitlab.aakumykov.audio_player_service.AudioPlayerService;
import com.gitlab.aakumykov.audio_player_service.Song;
import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events.DummyEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events.ToastEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.repository.BooksRepository;
import com.gitlab.aakumykov.collective_book_vocalization_2.repository.iBooksRepository;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

import java.util.ArrayList;
import java.util.List;

public class BookShowViewModel  extends AndroidViewModel implements LifecycleObserver {

    private final Application mApplication;
    private Book mCurrentBook;
    private EventBus mEventBus = EventBus.getDefault();


    // "Системные" методы
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private void onStart() {

        mCurrentBook = mBooksRepository.getBook(mBookId);

        mBookMutableLiveData.postValue(mCurrentBook);

        mEventBus.register(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private void onStop() {
        mEventBus.unregister(this);
    }

    @Subscribe
    public void onDummyEvent(@NonNull DummyEvent dummyEvent) {

    }

    // Для инициализации
    public static BookShowViewModel getViewModel(
            ViewModelStoreOwner viewModelStoreOwner,
            Application application,
            Class<BookShowViewModel> bookShowViewModelClass
    ) {
        BookShowViewModel.Factory factory = new BookShowViewModel.Factory(application);

        return new ViewModelProvider(viewModelStoreOwner, factory).get(bookShowViewModelClass);
    }


    public LiveData<Book> getBookLiveData() {
        return mBookMutableLiveData;
    }

    public void playBook() {

        List<Sentence> sentenceList = mCurrentBook.getSentenceList();
        List<Song> songList = new ArrayList<>();

        for (Sentence sentence : sentenceList) {
            if (sentence.isVocalized())
                songList.add(new Song(
                        sentence.getId(),
                        sentence.getText(),
                        mApplication.getFilesDir() + "/" + sentence.getFileName()
                ));
        }

        if (!songList.isEmpty())
            AudioPlayerService.playSongList(mApplication, songList);
        else
            mEventBus.post(new ToastEvent(mApplication.getApplicationContext(), R.string.BOOK_SHOW_book_not_vocalized));
    }

    public static class Factory extends ViewModelProvider.NewInstanceFactory {

        @NonNull
        private final Application mApplication;

        public Factory(@NonNull Application application) {
            mApplication = application;
        }

        @SuppressWarnings("unchecked") @NonNull @Override
        public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
            return (T) new BookShowViewModel(mApplication);
        }
    }


    // Для работы
    private final MutableLiveData<Book> mBookMutableLiveData = new MutableLiveData<>();
    private final iBooksRepository mBooksRepository = BooksRepository.getInstance();
    private String mBookId;

    public BookShowViewModel(@NonNull Application application) {
        super(application);
        mApplication = application;
    }

    public void setBookId(@NonNull String bookId) {
        mBookId = bookId;
    }

    @NonNull
    public String getBookId() {
        return mBookId;
    }
}
