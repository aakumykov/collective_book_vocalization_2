package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.content.Context;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.character_assign_dialogue.CharacterSelectedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.TextChangedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.TextLoadedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle.ActivityStopedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle.MenuCreatedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.progress.ErrorEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.progress.ProgressEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.new_character_dialog.events.AddNewCharacterErrorEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.new_character_dialog.events.AddNewCharacterRequestEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.new_character_dialog.events.AddNewCharacterSuccessEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.MultipleSentenceSelectedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.NoneSentencesSelectedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.OneSentenceSelectedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceSelectedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.CharacterButtonClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.PlayButtonClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.RecordButtonClickedEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class MainPresenter {

    private static final String TAG = MainPresenter.class.getSimpleName();

    private iMainView mMainView;
    private Context mAppContext;
    private EventBus mEventBus = EventBus.getDefault();

    private List<Sentence> mSentenceList = new ArrayList<>();
    private List<Sentence> mSelectedSentencesList = new ArrayList<>();
    private eSelectionMode mSelectionMode = eSelectionMode.NONE;

    private Book mBook;
    private eSentenceMode mSentenceMode;


    public MainPresenter(Context applicationContext) {
        mAppContext = applicationContext;

        mBook = new Book();

        initEventBus();
    }

    public void initEventBus() {
        mEventBus.register(this);
    }

    // Запуск и остановка "экрана"
    @Subscribe
    public void onMenuCreated(MenuCreatedEvent menuCreatedEvent) {
        mMainView = menuCreatedEvent.getMainView();

        if (mSentenceList.isEmpty())
            startWork();
        else
            continueWork();
    }

    @Subscribe
    public void onViewStopped(ActivityStopedEvent activityStopedEvent) {
        mEventBus.unregister(this);
        mMainView = null;
        mAppContext = null;
    }


    // "Нажатие" предложений
    @Subscribe
    public void onSentenceClicked(SentenceClickedEvent sentenceClickedEvent) {
        Sentence sentence = sentenceClickedEvent.getSentence();

        /* Объект Sentence передаётся по ссылке, так что
           обновлять его в списке не требуется. */
        sentence.setSelected(!sentence.isSelected());

        if (sentence.isSelected())
            mSelectedSentencesList.add(sentence);
        else
            mSelectedSentencesList.remove(sentence);

        detectSelectionMode();

        postSentenceSelectionEvent(sentence);
        postUpdateTextViewEvent();
    }


    // Нажатие кнопок панели инструментов
    @Subscribe
    public void onCharacterButtonClicked(CharacterButtonClickedEvent characterButtonClickedEvent) {
        mMainView.showCharacterAssignDialogue(mBook.getCharactersList());
    }

    @Subscribe
    public void onRecordButtonClicked(RecordButtonClickedEvent recordButtonClickedEvent) {

    }

    @Subscribe
    public void onPlayButtonClicked(PlayButtonClickedEvent playButtonClickedEvent) {

    }


    // Запрос на добавление пользователя
    @Subscribe
    public void onAddNewCharacterRequest(AddNewCharacterRequestEvent event) {

        try {
            Character characterName = event.getName();
            mBook.addCharacter(characterName);
            mEventBus.post(new AddNewCharacterSuccessEvent(characterName));
        }
        catch (Book.CharacterNameIsEmptyException e) {
            String errorMsg = mAppContext.getString(R.string.NEW_CHARACTER_DIALOGUE_name_cannot_be_empty_error);
            mEventBus.post(new AddNewCharacterErrorEvent(errorMsg));
        }
        catch (Book.CharacterAlreadyExistsException e) {
            String errorMsg = mAppContext.getString(R.string.NEW_CHARACTER_DIALOGUE_character_already_exists_error);
            mEventBus.post(new AddNewCharacterErrorEvent(errorMsg));
        }
        catch (Book.CharacterNameException e) {
            mEventBus.post(new AddNewCharacterErrorEvent(ExceptionUtils.getMessage(e)));
            e.printStackTrace();
        }
    }


    // Выбран "назначаемый" пользователь
    @Subscribe
    public void onCharacterSelected(CharacterSelectedEvent characterSelectedEvent) {
        switch (mSelectionMode) {
            case SINGLE:
            case MULTIPLE:
                assignCharacterToSelectedSentences(characterSelectedEvent.getCharacter());
                break;
            case MIXED:
                assignCharacterToMixedSelectedSentences(characterSelectedEvent.getCharacter());
                break;
            default:
                throw new RuntimeException("Некорректный режим выделения предложений");
        }
    }

    private void assignCharacterToSelectedSentences(@NonNull Character character) {
        for (Sentence sentence : mSelectedSentencesList) {
            sentence.assignCharacter(character);
            sentence.setSelected(false);
        }

        postUpdateTextViewEvent();

        mSelectedSentencesList.clear();
        mEventBus.postSticky(new NoneSentencesSelectedEvent());
    }

    private void assignCharacterToMixedSelectedSentences(@NonNull Character character) {

    }


    private void startWork() {
        mEventBus.post(new ProgressEvent(R.string.loading_book));

        String bookText = RawBookLoader.readBookFromResource(mAppContext, R.raw.book1);
        if (null == bookText) {
            String errorMsg = mAppContext.getString(R.string.error_loading_book);
            mEventBus.post(new ErrorEvent(errorMsg));
            return;
        }

        mSentenceList = TextProcessor.splitTextToSentences(bookText);

        mEventBus.post(new TextLoadedEvent(mSentenceList));
    }

    private void continueWork() {
        mEventBus.post(new TextLoadedEvent(mSentenceList));
    }


    private void detectSelectionMode() {
        int selectedSentencesCount = mSelectedSentencesList.size();

        if (0 == selectedSentencesCount) {
            mSelectionMode = eSelectionMode.NONE;
//            mSentenceSelectedEvent = new NoneSentencesSelectedEvent();
        }
        else if (1 == selectedSentencesCount) {
            mSelectionMode = eSelectionMode.SINGLE;
//            mSentenceSelectedEvent = new OneSentenceSelectedEvent(sentence);
        }
        else {
            Object[] sentenceModes = mSelectedSentencesList
                    .stream()
                    .map(new Function<Sentence, eSentenceMode>() {
                        @Override
                        public eSentenceMode apply(Sentence sentence) {
                            return sentence.getMode();
                        }
                    })
                    .distinct()
                    .toArray();

            int sentenceModesCount = sentenceModes.length;

            if (1 == sentenceModesCount) {
                mSentenceMode = (eSentenceMode) sentenceModes[0];
                mSelectionMode = eSelectionMode.MULTIPLE;
                /*mSentenceSelectedEvent = new MultipleSentenceSelectedEvent(
                        mSelectedSentenceList,
                        (eSentenceMode) sentenceModes[0],
                        true
                );*/
            }
            else {
                mSelectionMode = eSelectionMode.MIXED;
                /*mSentenceSelectedEvent = new MultipleSentenceSelectedEvent(
                        mSelectedSentenceList,
                        null,
                        false
                );*/
            }
        }

    }

    private void postSentenceSelectionEvent(Sentence sentence) {

        SentenceSelectedEvent sentenceSelectedEvent = null;

        switch (mSelectionMode) {
            case NONE:
                sentenceSelectedEvent = new NoneSentencesSelectedEvent();
                break;
            case SINGLE:
                sentenceSelectedEvent = new OneSentenceSelectedEvent(sentence);
                break;
            case MULTIPLE:
                sentenceSelectedEvent = new MultipleSentenceSelectedEvent(mSelectedSentencesList, mSentenceMode, true);
                break;
            case MIXED:
                sentenceSelectedEvent = new MultipleSentenceSelectedEvent(mSelectedSentencesList, null, false);
                break;
            default:
                throw new RuntimeException("Неизвестное значение mSelectionMode: "+mSelectionMode);
        }

        if (null != sentenceSelectedEvent)
            mEventBus.postSticky(sentenceSelectedEvent);
    }

    private void postUpdateTextViewEvent() {
        mEventBus.post(new TextChangedEvent(mSentenceList));
    }


}
