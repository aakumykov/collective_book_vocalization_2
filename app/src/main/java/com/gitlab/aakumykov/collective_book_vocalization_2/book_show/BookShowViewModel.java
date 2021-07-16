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

import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.repository.BooksRepository;
import com.gitlab.aakumykov.collective_book_vocalization_2.repository.iBooksRepository;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

public class BookShowViewModel  extends AndroidViewModel implements LifecycleObserver {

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
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private void onStart() {

        if (mBooksRepository.hasBook(mBookId))
            loadBookFromRepository();
        else
            loadBookFromServer();
    }

    public void setBookId(@NonNull String bookId) {
        mBookId = bookId;
    }

    @NonNull
    public String getBookId() {
        return mBookId;
    }


    private void loadBookFromRepository() {
        mBookMutableLiveData.postValue( mBooksRepository.getBook(mBookId) );
    }


    private void loadBookFromServer() {

        RemoteBookLoader.loadBook(mBookId, new RemoteBookLoader.BookLoadCallbacks() {
            @Override
            public void onBookLoadSuccess(@NonNull Book book) {
                loadSentences(book);
            }

            @Override
            public void onBookLoadError(@NonNull String errorMsg) {

            }
        });
    }

    private void loadSentences(@NonNull Book book) {

        RemoteBookLoader.loadSentencesOfBook(book.getId(), new RemoteBookLoader.SentencesLoadCallbacks() {
            @Override
            public void onSentencesLoadSuccess(@NonNull List<Sentence> sentenceList) {
                book.setSentenceList(sentenceList);
                loadHeroes(book);
            }

            @Override
            public void onSentencesLoadError(@NonNull String errorMsg) {

            }
        });
    }

    private void loadHeroes(@NonNull Book book) {

        RemoteBookLoader.loadHeroesOfBook(book.getId(), new RemoteBookLoader.HeroesLoadCallbacks() {
            @Override
            public void onHeroesLoadSuccess(@NonNull List<Hero> heroList) {
                book.setHeroList(heroList);
                mBookMutableLiveData.postValue(book);
                mBooksRepository.addBook(book);
            }

            @Override
            public void onHeroesLoadError(@NonNull String errorMsg) {

            }
        });
    }
}
