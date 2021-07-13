package com.gitlab.aakumykov.collective_book_vocalization_2.books_list;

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
import com.gitlab.aakumykov.collective_book_vocalization_2.repository.BooksRepository;
import com.gitlab.aakumykov.collective_book_vocalization_2.repository.iBooksRepository;

import java.util.ArrayList;
import java.util.List;

public class BooksListViewModel extends AndroidViewModel implements LifecycleObserver {

    private final MutableLiveData<List<Book>> mBooksListMutableLiveData = new MutableLiveData<>();
    private final iBooksRepository mBooksRepository = BooksRepository.getInstance();
    private List<Book> mBooksList;


    // Конструктор
    public BooksListViewModel(@NonNull Application application) {
        super(application);
    }


    public LiveData<List<Book>> getBooksListLiveData() {
        return mBooksListMutableLiveData;
    }


    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private void onStart() {

        // TODO: список книг дублируется в mBooksList и mBooksListMutableLiveData ...
        if (null == mBooksList) {
            mBooksList = new ArrayList<>( mBooksRepository.getBooksList() );
            mBooksListMutableLiveData.postValue(mBooksList);
        }
    }


    // Класс фабрики и метод, его использующий
    public static BooksListViewModel getViewModel(
            ViewModelStoreOwner viewModelStoreOwner,
            Application application,
            Class<BooksListViewModel> booksListViewModelClass
    ) {
        BooksListViewModel.Factory factory = new BooksListViewModel.Factory(application);

        return new ViewModelProvider(viewModelStoreOwner, factory).get(booksListViewModelClass);
    }

    public void refreshBooksList() {

        mBooksList.clear();
        mBooksList.addAll(mBooksRepository.getBooksList());
        mBooksListMutableLiveData.postValue(mBooksList);
    }

    public static class Factory extends ViewModelProvider.NewInstanceFactory {

        @NonNull
        private final Application mApplication;

        public Factory(@NonNull Application application) {
            mApplication = application;
        }

        @SuppressWarnings("unchecked") @NonNull @Override
        public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
            return (T) new BooksListViewModel(mApplication);
        }

    }
}
