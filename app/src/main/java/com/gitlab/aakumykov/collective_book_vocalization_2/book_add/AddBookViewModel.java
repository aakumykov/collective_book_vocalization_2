package com.gitlab.aakumykov.collective_book_vocalization_2.book_add;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;

import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.repository.BooksRepository;
import com.gitlab.aakumykov.collective_book_vocalization_2.repository.iBooksRepository;

public class AddBookViewModel extends AndroidViewModel {

    public static AddBookViewModel getViewModel(
            ViewModelStoreOwner viewModelStoreOwner,
            Application application,
            Class<AddBookViewModel> addBookViewModelClass
    ) {
        Factory factory = new Factory(application);

        return new ViewModelProvider(viewModelStoreOwner, factory).get(addBookViewModelClass);
    }

    public static class Factory extends ViewModelProvider.NewInstanceFactory {

        @NonNull
        private final Application mApplication;

        public Factory(@NonNull Application application) {
            mApplication = application;
        }

        @SuppressWarnings("unchecked") @NonNull @Override
        public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
            return (T) new AddBookViewModel(mApplication);
        }

    }


    private final MutableLiveData<ePageState> mPageStateMutableLiveData = new MutableLiveData<>();
    private final iBooksRepository mBooksRepository = BooksRepository.getInstance();

    public AddBookViewModel(@NonNull Application application) {
        super(application);
    }


    public LiveData<ePageState> getPageStateLiveData() {
        return mPageStateMutableLiveData;
    }


    public void saveBook(Book book) {

        mPageStateMutableLiveData.postValue(ePageState.PROGRESS);

        mBooksRepository.addBook(book);

        mPageStateMutableLiveData.postValue(ePageState.SUCCESS);
    }

    public void onCancelButtonClicked() {

    }

}
