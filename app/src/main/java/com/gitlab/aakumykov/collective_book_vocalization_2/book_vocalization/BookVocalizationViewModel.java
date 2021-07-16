package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.gitlab.aakumykov.audio_recorder.recording_events.AudioRecordCancelledEvent;
import com.gitlab.aakumykov.audio_recorder.recording_events.AudioRecordCompleteEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.Config;
import com.gitlab.aakumykov.collective_book_vocalization_2.FileUploader;
import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.RawTextLoader;
import com.gitlab.aakumykov.collective_book_vocalization_2.TextProcessor;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.character_assign_dialogue.events.CharacterSelectedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.character_assign_dialogue.events.CharacterSelectionCancelledEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.msg.ErrorMsg;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.msg.ProgressMsg;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.new_character_dialogue.events.NewBookHeroAddingEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.new_character_dialogue.events.NewBookHeroSuccessEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.utils.GroupSelectionModeDetector;
import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.repository.BooksRepository;
import com.gitlab.aakumykov.collective_book_vocalization_2.repository.iBooksRepository;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.MultipleSentenceSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.NoneSentencesSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.OneSentenceSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceSelectionEvent;
import com.gitlab.aakumykov.firestore_uploading_service.FileUploadingTask;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class BookVocalizationViewModel extends AndroidViewModel implements LifecycleObserver, FileUploader.Callbacks {

    private static final String TAG = BookVocalizationViewModel.class.getSimpleName();
    private static final String TAG_EVENT_BUS = "TAG_EVENT_BUS";

    @SuppressLint("StaticFieldLeak")
    private final Context mAppContext;

    private String mBookId;
    private Book mBook;
    private final List<Sentence> mSelectedSentences = new ArrayList<>();

    private final EventBus mEventBus = EventBus.getDefault();

    private final iBooksRepository mBooksRepository = BooksRepository.getInstance();

    private final FileUploader mFileUploader;

    private final MutableLiveData<ProgressMsg> mProgressMessageLiveData = new MutableLiveData<>();
    private final MutableLiveData<ErrorMsg> mErrorMessageLiveData = new MutableLiveData<>();
    private final MutableLiveData<Book> mBookLiveData = new MutableLiveData<>();
    private final MutableLiveData<SentenceSelectionEvent> mSentenceSelectionLiveData = new MutableLiveData<>();


    private interface iBookLoadedCallback {
        void onBookLoaded();
    }


    public BookVocalizationViewModel(@NonNull Application application) {
        super(application);

        mAppContext = application.getApplicationContext();

        mFileUploader = new FileUploader(mAppContext, this);
    }


    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private void onStart() {

        mEventBus.register(this);

        if (null != mBook) {
            displayCurrentBook();
            return;
        }

        if (!mBooksRepository.hasBook(mBookId))
            loadBookFromResource(mBookId);

        readBookFromRepository(mBookId, this::displayCurrentBook);
    }


    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private void onStop() {
        mEventBus.unregister(this);
    }


    // Событие выделения предложений
    @Subscribe
    public void onSentenceClicked(SentenceClickedEvent sentenceClickedEvent) {

        Sentence sentence = sentenceClickedEvent.getSentence();

        String groupId = sentence.getGroupId();

        // Выделение/снятие выделения предложений
        if (sentence.isSelected()) {
            sentence.setSelected(false);
            mSelectedSentences.remove(sentence);

            // Снятие выделения с группы предложений
            if (null != groupId)
                clearGroupSelection(groupId);
        }
        else {
            sentence.setSelected(true);
            mSelectedSentences.add(sentence);

            // Выделение предложений, озвученных в группе
            if (null != groupId)
                selectGroup(groupId);

            Collections.sort(mSelectedSentences, new Comparator<Sentence>() {
                @Override
                public int compare(Sentence sentence1, Sentence sentence2) {
                    return sentence1.getOrderNum() - sentence2.getOrderNum();
                }
            });
        }

        // Отправка сигнала
        sendSelectionChangedEvent();
    }


    // Событие выбора персонажа
    @Subscribe
    public void onCharacterSelectedEvent(CharacterSelectedEvent characterSelectedEvent) {

        Hero hero = characterSelectedEvent.getCharacter();

        for (Sentence sentence : mSelectedSentences) {

            sentence.assignHero(hero);

            mBooksRepository.updateSentence(sentence);
            mBooksRepository.updateHero(hero);
        }

        clearSelection();
    }

    @Subscribe
    public void onCharacterSelectionCancelled(CharacterSelectionCancelledEvent event) {
        clearSelection();
    }


    // Подписка на события добавления персонажей
    @Subscribe
    public void onAddNewCharacterRequest(NewBookHeroAddingEvent event) {

//        try {
            Hero hero = event.getHero();

            mBooksRepository.addHero(hero);

            mBook.addHero(hero);

            mEventBus.post(new NewBookHeroSuccessEvent(hero));
//        }
        /*catch (BookPOJO.CharacterNameIsEmptyException e) {
            mEventBus.post(new NewBookHeroErrorEvent(
                    getString(R.string.NEW_CHARACTER_DIALOGUE_name_cannot_be_empty_error)
            ));
            e.printStackTrace();
        }
        catch (BookPOJO.CharacterAlreadyExistsException e) {
            mEventBus.post(new NewBookHeroErrorEvent(
                    getString(R.string.NEW_CHARACTER_DIALOGUE_character_already_exists_error)
            ));
            e.printStackTrace();
        }
        catch (BookPOJO.CharacterNameException e) {
            mEventBus.post(new NewBookHeroErrorEvent(
                    ExceptionUtils.getMessage(e)
            ));
            e.printStackTrace();
        }*/
    }


    // Подписка на события аудио рекодера
    @Subscribe
    public void onAudioRecordComplete(AudioRecordCompleteEvent completeEvent) {

//        Log.d(TAG_EVENT_BUS, "onAudioRecordComplete()");

        String localFilePath = completeEvent.getFilePath();
        String fileName = Uri.fromFile(new File(localFilePath)).getLastPathSegment();
        String remoteFilePath = Config.REMOTE_AUDIO_RECORDS_DIR + "/" + mBook.getId() + "/" + fileName;

        String recordId = (mSelectedSentences.size() == 1) ?
                mSelectedSentences.get(0).getId() :
                UUID.randomUUID().toString();

        String groupId = (mSelectedSentences.size() > 1) ?
                UUID.randomUUID().toString() :
                null;

        for (Sentence sentence : mSelectedSentences) {
            sentence.setFileName(fileName);
            sentence.setSentenceMode(eSentenceMode.VOCALIZED);
            sentence.setRecordId(recordId);
            sentence.setGroupId(groupId);
        }

        // Сохраняю озвученные предложения в БД
        for (Sentence sentence : mSelectedSentences)
            mBooksRepository.updateSentence(sentence);

        mFileUploader.upload(new FileUploadingTask(
                recordId,
                localFilePath,
                remoteFilePath
        ));
    }

    @Subscribe
    public void onAudioRecordCancelled(AudioRecordCancelledEvent cancelledEvent) {
        Log.d(TAG, "озвучка отменена");
    }


    // FileUploader.Callbacks
    @Override
    public void onFileUploadingSuccess(@NonNull FileUploadingTask fileUploadingTask) {

        String recordId = fileUploadingTask.getTaskId();

        List<Sentence> sentencesWithThatRecord = mBook
                .getSentenceList()
                .stream()
                .filter(new Predicate<Sentence>() {
                    @Override
                    public boolean test(Sentence sentence) {
                        return recordId.equals(sentence.getRecordId());
                    }
                })
                .collect(Collectors.toList());

        for (Sentence sentence : sentencesWithThatRecord) {
            sentence.setSentenceMode(eSentenceMode.SAVED);
            mBooksRepository.updateSentence(sentence);
        }

        clearSelection();
    }

    @Override
    public void onFileUploadingError(@NonNull FileUploadingTask fileUploadingTask, @NonNull String errorMsg) {

        mErrorMessageLiveData.postValue(new ErrorMsg(errorMsg));

        clearSelection();
    }


    // Публичные методы
    public void setBookId(@NonNull String bookId) {
        mBookId = bookId;
    }

    public LiveData<ProgressMsg> getProgressMessageLiveData() {
        return mProgressMessageLiveData;
    }

    public LiveData<ErrorMsg> getErrorMessageLiveData() {
        return mErrorMessageLiveData;
    }

    public LiveData<Book> getBookLiveData() {
        return mBookLiveData;
    }

    public LiveData<SentenceSelectionEvent> getSentenceSelectionLiveData() {
        return mSentenceSelectionLiveData;
    }


    public String getRecodringId() {
        return UUID.randomUUID().toString();
    }

    public String getSelectedText() {
        StringBuilder stringBuilder = new StringBuilder();
        for (Sentence sentence : mSelectedSentences)
            stringBuilder.append(sentence.getText());
        return stringBuilder.toString();
    }


    public List<Sentence> getSelectedSentences() {
        return new ArrayList<>(mSelectedSentences);
    }

    public void unselectSentence(@NonNull String sentenceId) {

        List<Sentence> unselectedSentences = new ArrayList<>();

        for (Sentence sentence : mSelectedSentences) {

            if (sentenceId.equals(sentence.getId())) {

                String groupId = sentence.getGroupId();

                if (null != groupId)
                    unselectedSentences.addAll(findSentenceGroup(groupId));
                else
                    unselectedSentences.add(sentence);
            }
        }

        for (Sentence sentence : unselectedSentences)
            sentence.setSelected(false);

        for (Sentence sentence : unselectedSentences)
            mSelectedSentences.remove(sentence);

        sendSelectionChangedEvent();
    }

    private List<Sentence> findSentenceGroup(@NonNull String groupId) {

        return mSelectedSentences.stream()
                .filter(sentence -> groupId.equals(sentence.getGroupId()))
                .collect(Collectors.toList());
    }


    // Частные методы
    private void displayCurrentBook() {
        mBookLiveData.postValue(mBook);
    }

    private void readBookFromRepository(String bookId, iBookLoadedCallback bookLoadedCallback) {

        sendProgressMsg(new ProgressMsg(R.string.loading_book));

        mBook = mBooksRepository.getBook(bookId);
        if (null == mBook) {
            sendErrorMsg(new ErrorMsg(R.string.error_loading_book));
            return;
        }

        bookLoadedCallback.onBookLoaded();
    }

    private void loadBookFromResource(@NonNull String bookId) {

        Log.d(TAG, "loadBookFromResource()");

        sendProgressMsg(new ProgressMsg(R.string.loading_book));

        @Nullable
        String bookText = RawTextLoader.readTextFromResource(mAppContext, R.raw.book1);

        if (null == bookText) {
            sendErrorMsg(new ErrorMsg(R.string.error_loading_book));
            return;
        }

        List<Sentence> sentenceList = TextProcessor.splitTextToSentences(bookText, bookId);

        if (0 == sentenceList.size()) {
            sendErrorMsg(new ErrorMsg(R.string.error_loading_book));
            return;
        }


        Book book = new Book(bookId, sentenceList.get(0).getText());
        book.setSentenceList(sentenceList);

        // TODO: на время реализации хранения Hero
        mBooksRepository.removeBook(book);

        mBooksRepository.addBook(book);
    }

    private void sendErrorMsg(ErrorMsg errorMsg) {
        mErrorMessageLiveData.postValue(errorMsg);
    }

    private void sendProgressMsg(ProgressMsg progressMsg) {
        mProgressMessageLiveData.postValue(progressMsg);
    }


    private SentenceSelectionEvent detectSentenceSelectionEvent() {

        int selectedItemsCount = mSelectedSentences.size();

        if (0 == selectedItemsCount) {
            return new NoneSentencesSelectionEvent();
        }
        else if (1 == selectedItemsCount) {
            return new OneSentenceSelectionEvent(mSelectedSentences.get(0).getSentenceMode());
        }
        else {
            return new MultipleSentenceSelectionEvent(
                    GroupSelectionModeDetector.detectGroupMode(
                            mSelectedSentences,
                            mBook.getSentenceList()
                    )
            );
        }
    }

    private void sendSelectionChangedEvent() {

        sendSelectionChangedEvent(
                detectSentenceSelectionEvent()
        );
    }

    private void sendSelectionChangedEvent(SentenceSelectionEvent sentenceSelectionEvent) {

        mSentenceSelectionLiveData.postValue(sentenceSelectionEvent);
    }

    private void clearSelection() {

        for (Sentence sentence : mSelectedSentences)
            sentence.setSelected(false);

        mSelectedSentences.clear();

        mBookLiveData.postValue(mBook);

        sendSelectionChangedEvent(new NoneSentencesSelectionEvent());
    }

    private void selectGroup(@NonNull String groupId) {

        mBook.getSentenceList().stream()
                .filter(sentence -> groupId.equals(sentence.getGroupId()))
                .forEach(sentence -> {
                    sentence.setSelected(true);
                    mSelectedSentences.add(sentence);
                });
    }

    private void clearGroupSelection(@NonNull String groupId) {

        mBook.getSentenceList().stream()
                .filter(sentence -> groupId.equals(sentence.getGroupId()))
                .forEach(sentence -> sentence.setSelected(false));
    }


    // Вспомогательные методы
    private String getString(int stringResourceId) {
        return mAppContext.getResources().getString(stringResourceId);
    }


    // Фабрика ViewModel
    public static class Factory extends ViewModelProvider.NewInstanceFactory {

        @NonNull
        private final Application mApplication;

        public Factory(@NonNull Application application) {
            mApplication = application;
        }

        @SuppressWarnings("unchecked") @NonNull @Override
        public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
            return (T) new BookVocalizationViewModel(mApplication);
        }

    }
}
