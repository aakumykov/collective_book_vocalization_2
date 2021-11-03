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
import com.gitlab.aakumykov.audio_player_service.other.SoundTrack;
import com.gitlab.aakumykov.audio_player_service.other.iSoundTrack;
import com.gitlab.aakumykov.collective_book_vocalization_2.App;
import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.repository.BooksRepository;
import com.gitlab.aakumykov.collective_book_vocalization_2.repository.iBooksRepository;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.ArrayList;
import java.util.List;

public class BookShowViewModel  extends AndroidViewModel implements LifecycleObserver {

    private final Application mApplication;
    private Book mBook;
    private static String lastGroupId;


    // "Системные" методы
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private void onStart() {

        mBook = mBooksRepository.getBook(mBookId);
        mBookMutableLiveData.postValue(mBook);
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


    @NonNull
    public String getBookId() {
        return mBookId;
    }

    public void setBookId(@NonNull String bookId) {
        mBookId = bookId;
    }


    public void startPlayingBook() {

        List<iSoundTrack> songList = collectSongs(mBook.getSentenceList());

        if (!songList.isEmpty())
            AudioPlayerService.play(mApplication, songList);
        else
            App.showToast(R.string.BOOK_SHOW_book_not_vocalized);
    }

    public void pausePlayingBook() {
        AudioPlayerService.pause(mApplication.getApplicationContext());
    }


    private List<iSoundTrack> collectSongs(List<Sentence> sentenceList) {

        List<iSoundTrack> songList = new ArrayList<>();

        for (Sentence sentence : sentenceList) {

            if (sentence.isVocalized()) {

                SoundTrack song = new SoundTrack(
                        sentence.getId(),
                        sentence.getText(),
                        mApplication.getFilesDir() + "/" + sentence.getFileName()
                );

                String groupId = sentence.getGroupId();

                // Если предложение озвучено в группе,
                if (null != groupId) {
                    // добавляю метку группы в Song,
//                    song.setGroupId(groupId);

                    // пропускаю последующие предложения группы.
                    if (groupId.equals(lastGroupId))
                        continue;
                }

                songList.add(song);

                lastGroupId = groupId;
            }
        }

        return songList;
    }
}
