package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.net.Uri;
import android.os.Build;
import android.util.Log;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.character_assign_dialogue.CharacterSelectedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.PlayErrorEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.PlayStoppedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.RecordResumedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.SentencePlayStartEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.TextChangedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.TextLoadedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle.ActivityStopedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle.MenuCreatedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.progress.ErrorEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.progress.ProgressEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.new_character_dialogue.events.AddNewCharacterErrorEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.new_character_dialogue.events.AddNewCharacterRequestEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.new_character_dialogue.events.AddNewCharacterSuccessEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.input_events.play_events.PlayPausedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.input_events.play_events.PlayStartedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.input_events.record_events.RecordDoneEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.input_events.record_events.RecordStartEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.input_events.record_events.RecordStopEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.output_events.CloseButtonClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.output_events.DialogueDismissedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.output_events.RecordButtonClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.output_events.SaveButtonClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.MultipleSentenceSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.NoneSentencesSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.OneSentenceSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceSelectionEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.CharacterToolbarButtonClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.PlayToolbarButtonClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.RecordToolbarButtonClickedEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

import java.io.File;
import java.io.IOException;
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

    private Book mBook;
    
    private SentenceSelectionEvent mSentenceSelectionEvent;

    private eRecorderState mRecorderState = eRecorderState.INITIAL;
    private MediaRecorder mRecorder;
    
    private Object mPersistentEvent;
    private String mRecordedFileName;

    private MediaPlayer mMediaPlayer;


    public MainPresenter() {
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
        mAppContext = menuCreatedEvent.getAppContext();

        if (mSentenceList.isEmpty())
            startWork();
        else
            continueWork();

        resendPersistentEvent();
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

        detectSelectionMode(sentence);

        clearSentenceSelectionEvents();
        mEventBus.postSticky(mSentenceSelectionEvent);

        mEventBus.post(new TextChangedEvent(mSentenceList));
    }

    private void clearSentenceSelectionEvents() {
        mEventBus.removeStickyEvent(NoneSentencesSelectionEvent.class);
        mEventBus.removeStickyEvent(OneSentenceSelectionEvent.class);
        mEventBus.removeStickyEvent(MultipleSentenceSelectionEvent.class);
    }

    private void detectSelectionMode(@NonNull Sentence sentence) {

        int selectedSentencesCount = mSelectedSentencesList.size();

        if (0 == selectedSentencesCount) {
            mSentenceSelectionEvent = new NoneSentencesSelectionEvent();
        }
        else if (1 == selectedSentencesCount) {
            mSentenceSelectionEvent = new OneSentenceSelectionEvent(sentence.getMode());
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
                eSentenceMode sentenceMode = (eSentenceMode) sentenceModes[0];
                mSentenceSelectionEvent = new MultipleSentenceSelectionEvent(
                        sentenceMode,
                        true
                );
            }
            else {
                mSentenceSelectionEvent = new MultipleSentenceSelectionEvent(
                        null,
                        false
                );
            }
        }
    }


    // Нажатие кнопок панели инструментов
    @Subscribe
    public void onCharacterToolbarButtonClicked(CharacterToolbarButtonClickedEvent characterToolbarButtonClickedEvent) {
        mMainView.showCharacterAssignDialogue(mBook.getCharactersList());
    }

    @Subscribe
    public void onRecordToolbarButtonClicked(RecordToolbarButtonClickedEvent recordToolbarButtonClickedEvent) {
        mMainView.showRecordingDialogue();
    }

    @Subscribe
    public void onPlayToolbarButtonClicked(PlayToolbarButtonClickedEvent playToolbarButtonClickedEvent) {
        if (mSentenceSelectionEvent instanceof OneSentenceSelectionEvent) {
            playOneSelectedSentence();
        }
        else
            sendToast(R.string.not_implemented_yet);
    }

    private void playOneSelectedSentence() {
        Sentence sentence = mSelectedSentencesList.get(0);

        try {
            playFile(sentence.getFileName());
            sendPlayerEvent(new SentencePlayStartEvent());
        }
        catch (IOException e) {
            e.printStackTrace();
        }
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

        if (mSentenceSelectionEvent instanceof NoneSentencesSelectionEvent) {
            mEventBus.post(new ToastEvent(
                    mAppContext.getString(R.string.none_sentenses_are_selected)
            ));
        }
        else if (mSentenceSelectionEvent instanceof OneSentenceSelectionEvent) {
            assignCharacterToSelectedSentences(characterSelectedEvent.getCharacter());
        }
        else if (mSentenceSelectionEvent instanceof MultipleSentenceSelectionEvent) {
            MultipleSentenceSelectionEvent multipleSentenceSelectionEvent =
                    (MultipleSentenceSelectionEvent) mSentenceSelectionEvent;

            if (multipleSentenceSelectionEvent.isSimilarMode()) {
                assignCharacterToSelectedSentences(characterSelectedEvent.getCharacter());
            }
            else {
                assignCharacterToMixedSelectedSentences(characterSelectedEvent.getCharacter());
            }
        }
    }

    private void assignCharacterToSelectedSentences(@NonNull Character character) {

        for (Sentence sentence : mSelectedSentencesList) {
            sentence.assignCharacter(character);
            sentence.setSelected(false);
        }

        mSelectedSentencesList.clear();

        clearSentenceSelectionEvents();
        mEventBus.postSticky(new NoneSentencesSelectionEvent());

        mEventBus.post(new TextChangedEvent(mSentenceList));
    }

    private void assignCharacterToMixedSelectedSentences(@NonNull Character character) {

    }


    // Нажата кнопка записи/воспроизведения диалога записи
    @Subscribe
    public void onRecordButtonClicked(RecordButtonClickedEvent event) {
        switch (mRecorderState) {
            case INITIAL:
                startRecording();
                break;

            case RECODING:
                stopOrPauseRecording();
                break;
            case RECORDING_PAUSED:
                continueRecording();
                break;

            case RECORDING_DONE:
            case PLAYING_STOPPED:
                startPlaying();
                break;

            case PLAYING:
                stopOrPausePlaying();
                break;
            case PLAYING_PAUSED:
                resumePlaying();
                break;

            default:
                throw new IllegalArgumentException("Неизвестное значение mRecorderState: "+mRecorderState);
        }
    }

    private void startRecording() {
        if (null == mRecorder || eRecorderState.RECORDING_PAUSED.equals(mRecorderState)) {
            try {
                mRecordedFileName = determineFilePath();

                mRecorder = new MediaRecorder();
                mRecorder.setAudioSource(MediaRecorder.AudioSource.MIC);
                mRecorder.setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP);
                mRecorder.setOutputFile(mRecordedFileName);
                mRecorder.setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB);

                mRecorder.prepare();
                mRecorder.start();

                mRecorderState = eRecorderState.RECODING;

                sendRecorderEvent(new RecordStartEvent());
            }
            catch (IOException | IllegalStateException e) {
                stopOrPauseRecording();
                Log.e(TAG, ExceptionUtils.getMessage(e), e);
                mEventBus.post(new ToastEvent(mAppContext, R.string.MEDIA_RECORDER_initialization_error));
            }
        }
    }

    private void stopOrPauseRecording() {
        releaseRecorder();
        mRecorderState = eRecorderState.RECORDING_DONE;
        sendRecorderEvent(new RecordStopEvent());
    }

    private void continueRecording() {
        if (null != mRecorder) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                mRecorder.resume();
                mRecorderState = eRecorderState.RECODING;
                sendRecorderEvent(new RecordResumedEvent());
            }
            else {
                mEventBus.post(new ToastEvent(mAppContext, R.string.MEDIA_RECORDER_not_supported_error));
            }
        }
    }

    private void startPlaying() {
        /*try {
            play(mRecordedFileName);

            mRecorderState = eRecorderState.PLAYING;
            sendRecorderEvent(new PlayStartedEvent());
        }
        catch (IOException e) {
            releasePlayer();

            mEventBus.post(new ToastEvent(mAppContext, R.string.error_playing_media));
            Log.e(TAG, ExceptionUtils.getMessage(e), e);
        }*/

        FilePlayer filePlayer = new FilePlayer(mAppContext, new FilePlayer.iFilePlayerCallbacks() {
            @Override
            public void onStarted() {
                mRecorderState = eRecorderState.PLAYING;
                sendPlayerEvent(new PlayStartedEvent());
            }

            @Override
            public void onPaused() {
                mRecorderState = eRecorderState.PLAYING_PAUSED;
                sendPlayerEvent(new PlayPausedEvent());
            }

            @Override
            public void onStopped() {
                mRecorderState = eRecorderState.PLAYING_STOPPED;
                sendPlayerEvent(new PlayStoppedEvent());
            }

            @Override
            public void onPlayError(String errorMsg) {
                mRecorderState = eRecorderState.PLAYING_ERROR;
                sendPlayerEvent(new PlayErrorEvent(errorMsg));
            }
        });

        filePlayer.play(mRecordedFileName);
    }

    private void stopOrPausePlaying() {
        if (null != mMediaPlayer) {
            mMediaPlayer.stop();

            mRecorderState = eRecorderState.PLAYING_PAUSED;
            sendRecorderEvent(new PlayPausedEvent());
        }
    }

    private void resumePlaying() {
        if (null != mMediaPlayer) {
            mMediaPlayer.start();
            mRecorderState = eRecorderState.PLAYING;
            sendRecorderEvent(new PlayStartedEvent());
        }
    }


    // Нажата кнопка закрытия диалога записи
    @Subscribe
    public void onRecordCloseButtonClicked(CloseButtonClickedEvent event) {

        switch (mRecorderState) {
            case INITIAL:
                closeRecordingDialogue();
                break;

            case RECODING:
            case RECORDING_PAUSED:
            case RECORDING_DONE:
                showCancelRecordingDialogue();
                break;

            case PLAYING:
            case PLAYING_PAUSED:
            case PLAYING_STOPPED:
                stopPlayingAndClose();
                break;

            default:
                break;
        }
    }

    private void showCancelRecordingDialogue() {
        mMainView.showCancelDialogue(
                R.string.RECORDING_DIALOGUE_cancel_recording,
                this::cancelRecording
        );
    }

    private void cancelRecording() {
        releaseRecorder();
        mRecorderState = eRecorderState.INITIAL;
        mEventBus.post(new RecordCancelledEvent());
    }

    private void stopPlayingAndClose() {
        mMediaPlayer.stop();
        closeRecordingDialogue();
    }

    private void closeRecordingDialogue() {
        mEventBus.post(new com.gitlab.aakumykov.collective_book_vocalization_2.RecordCancelledEvent());
    }


    // Нажата кнопка сохранения записи
    @Subscribe
    public void onRecordSaveButtonClicked(SaveButtonClickedEvent event) {

        mRecorderState = eRecorderState.INITIAL;

        if (mSentenceSelectionEvent instanceof OneSentenceSelectionEvent) {
            Sentence sentence = mSelectedSentencesList.get(0);
            sentence.setRecordedFileName(mRecordedFileName);
            sentence.setVocalizedInGroup(false);
        }
        else if (mSentenceSelectionEvent instanceof MultipleSentenceSelectionEvent) {
            for (Sentence sentence : mSelectedSentencesList) {
                sentence.setRecordedFileName(mRecordedFileName);
                sentence.setVocalizedInGroup(true);
            }
        }
        else {
            throw new IllegalStateException("Неизвестный режим выбора предложений: "+mSentenceSelectionEvent);
        }

        for (Sentence sentence : mSelectedSentencesList)
            sentence.setSelected(false);

        clearSelection();

        mEventBus.post(new RecordDoneEvent());
        mEventBus.post(new TextChangedEvent(mSentenceList));
    }

    private void clearSelection() {
        mSelectedSentencesList.clear();
        mEventBus.post(new NoneSentencesSelectionEvent());
    }


    // Диалог записи закрылся
    @Subscribe
    public void onRecordingDialogueDismissed(DialogueDismissedEvent event) {
        clearPersistentEvent();
    }


    // Вспомогательные методы
    private void sendRecorderEvent(Object event) {
        sendPersistentEvent(event);
    }

    private void sendPlayerEvent(Object event) {
        sendPersistentEvent(event);
    }

    private void sendPersistentEvent(Object event) {
        mPersistentEvent = event;
        mEventBus.post(mPersistentEvent);
    }

    private void resendPersistentEvent() {
        if (null != mPersistentEvent)
            mEventBus.post(mPersistentEvent);
    }

    private void clearPersistentEvent() {
        mPersistentEvent = null;
    }

    private String determineFilePath() throws IllegalStateException {
        String dirName = mAppContext.getFilesDir().toString();
        String fileName;

        if (mSentenceSelectionEvent instanceof OneSentenceSelectionEvent) {
            fileName = mSelectedSentencesList.get(0).getKey();
        }
        else if (mSentenceSelectionEvent instanceof MultipleSentenceSelectionEvent) {
            List<String> selectedSentencesKeys = new ArrayList<>();
            for (Sentence sentence : mSelectedSentencesList)
                selectedSentencesKeys.add(sentence.getKey());
            fileName = MyArrayUtils.join("__", selectedSentencesKeys);
        }
        else {
            throw new IllegalStateException("Некорректный выбор предложений");
        }

        return dirName + "/" + fileName + ".3gp";
    }

    private void releaseRecorder() {
        if (null != mRecorder) {
            mRecorder.stop();
            mRecorder.release();
            mRecorder = null;
        }
    }

    private void playFile(String fileName) throws IOException {

        Uri myUri = Uri.fromFile(new File(fileName));

        mMediaPlayer = new MediaPlayer();

        mMediaPlayer.setAudioAttributes(
                new AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .build()
        );

        mMediaPlayer.setDataSource(mAppContext, myUri);

        mMediaPlayer.prepare();
        mMediaPlayer.start();
    }

    private void releasePlayer() {
        if (null != mMediaPlayer) {
            mMediaPlayer.release();
            mMediaPlayer = null;
        }
    }

    private void sendEvent(Object event) {
        mEventBus.post(event);
    }

    private void sendToast(int stringResourceId) {
        mEventBus.post(new ToastEvent(mAppContext, stringResourceId));
    }

    private void sendToast(@NonNull String text) {
        mEventBus.post(new ToastEvent(text));
    }
}
