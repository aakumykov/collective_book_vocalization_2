package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization;

import android.Manifest;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;

import com.gitlab.aakumykov.audio_player_service.AudioPlayerService;
import com.gitlab.aakumykov.audio_player_service.other.SoundTrack;
import com.gitlab.aakumykov.audio_player_service.other.iSoundTrack;
import com.gitlab.aakumykov.audio_player_service.player_states.PlayerState;
import com.gitlab.aakumykov.audio_recorder.TextVocalizationDialogue;
import com.gitlab.aakumykov.collective_book_vocalization_2.BasicActivity;
import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.book_view_model.BookVocalizationViewModel;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.book_view_model.BookVocalizationViewModelFactory;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.character_assign_dialogue.CharacterAssignDialogue;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.msg.ErrorMsg;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.msg.ProgressMsg;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.toolbar_controller.ToolbarController;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.utils.SpansCreator;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.utils.TextDisplayController;
import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.ActivityBookVocalizationBinding;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceSelectionEvent;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

import permissions.dispatcher.NeedsPermission;
import permissions.dispatcher.RuntimePermissions;

@RuntimePermissions
public class BookVocalizationActivity extends BasicActivity
{
    private static final String TAG = BookVocalizationActivity.class.getSimpleName();

    public static final String BOOK_ID = "BOOK_ID";
    public static final String RECORDING_DIALOGUE_TAG = "RECORDING_DIALOGUE";

    private ActivityBookVocalizationBinding mViewBinding;
    private BookVocalizationViewModel mBookVocalizationViewModel;

    private ToolbarController mToolbarController;
    private TextDisplayController mTextDisplayController;


    // "Системные" методы
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setPageTitle(R.string.BOOK_VOCALIZATION_page_title);
        activateUpButton();

        prepareLayout();

        prepareBookViewModel();

        prepareToolbarController();

        prepareTextDisplayController();

        prepareLiveData();

        processIntent();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);

        getMenuInflater().inflate(R.menu.main_buttons, menu);
        mToolbarController.setMenu(menu);

        resendSentenceSelectionEvent();

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int itemId = item.getItemId();

        if (R.id.actionArtist == itemId) {
            onArtistButtonClicked();
        }
        else if (R.id.actionRecord == itemId) {
            onRecordButtonClicked();
        }
        else if (R.id.actionPlay == itemId) {
            onPlayButtonClicked();
        }
        else if (R.id.actionTest == itemId) {

        }
        else if (android.R.id.home == itemId) {
            onBackPressed();
        }
        else {
            return super.onOptionsItemSelected(item);
        }

        return true;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull @NotNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        BookVocalizationActivityPermissionsDispatcher.onRequestPermissionsResult(this, requestCode, grantResults);
    }



    // Методы первоначальной настройки
    private void prepareLayout() {

        mViewBinding = ActivityBookVocalizationBinding.inflate(getLayoutInflater());

        setContentView(mViewBinding.getRoot());
    }

    private void prepareBookViewModel() {

        BookVocalizationViewModelFactory factory = new BookVocalizationViewModelFactory(getApplication());

        mBookVocalizationViewModel = new ViewModelProvider(this, factory).get(BookVocalizationViewModel.class);

        getLifecycle().addObserver(mBookVocalizationViewModel);
    }

    private void prepareToolbarController() {
        mToolbarController = new ToolbarController();
        getLifecycle().addObserver(mToolbarController);
    }

    private void prepareTextDisplayController() {
        mTextDisplayController = new TextDisplayController(
                mViewBinding.bookTextView,
                new SpansCreator(this)
        );
    }

    private void prepareLiveData() {

        mBookVocalizationViewModel.getProgressMessageLiveData().observe(this, this::onProgressMessageLiveData);

        mBookVocalizationViewModel.getErrorMessageLiveData().observe(this, this::onErrorMessageLiveData);

        mBookVocalizationViewModel.getBookLiveData().observe(this, this::onBookLiveData);

        mBookVocalizationViewModel.getSentenceSelectionLiveData().observe(this, this::onSelectionChangeLiveData);

        AudioPlayerService.getPlayerStateLiveData().observe(this, this::onPlayerStateChanged);
    }

    private void processIntent() {
        Intent intent = getIntent();
        String bookId = intent.getStringExtra(BOOK_ID);
        mBookVocalizationViewModel.setBookId(bookId);
    }


    // Методы реагирования на LiveData
    private void onBookLiveData(Book book) {
        hideProgressMessage();
        displayBook(book);
    }

    private void onSelectionChangeLiveData(SentenceSelectionEvent sentenceSelectionEvent) {

        mToolbarController.processSentenceSelection(sentenceSelectionEvent);

        mViewBinding.bookTextView.invalidate();
    }

    private void onProgressMessageLiveData(ProgressMsg progressMessage) {
        hideErrorMessage();
        showProgressMessage(progressMessage);
    }

    private void onErrorMessageLiveData(ErrorMsg errorMsg) {
        hideProgressMessage();
        showErrorMessage(errorMsg);
    }

    private void onPlayerStateChanged(PlayerState playerState) {

        switch (playerState.getPlayerMode()) {
            case STOPPED:
                onSentencePlayFinished(playerState.getSoundTrack());
                break;
        }
    }

    private void onSentencePlayFinished(@Nullable iSoundTrack musicItem) {
        if (null != musicItem)
            mBookVocalizationViewModel.unselectSentence(musicItem.getId());
        else
            Log.e(TAG, "musicItem is null");
    }


    // "Мелкие" методы изменения интерфейса
    private void showProgressMessage(@NonNull ProgressMsg progressMsg) {
        mViewBinding.progressTextView.setText(progressMsg.getText(this));
        mViewBinding.progressTextView.setVisibility(View.VISIBLE);

        mViewBinding.progressBar.setVisibility(View.VISIBLE);
    }

    private void hideProgressMessage() {
        mViewBinding.progressTextView.setVisibility(View.GONE);

        mViewBinding.progressBar.setVisibility(View.GONE);
    }

    private void showErrorMessage(@NonNull ErrorMsg errorMsg) {
        mViewBinding.errorTextView.setText(errorMsg.getText(this));
        mViewBinding.errorTextView.setVisibility(View.VISIBLE);
    }

    private void hideErrorMessage() {
        mViewBinding.errorTextView.setVisibility(View.GONE);
    }


    // "Главный" метод отображения книги
    private void displayBook(@NonNull Book book) {

        setPageTitle(getString(
                R.string.BOOK_VOCALIZATION_page_title_extended,
                book.getTitle()
        ));

        mTextDisplayController.displaySentenceList(book.getSentenceList());
    }


    // Нажата кнопка назначения персонажа
    private void onArtistButtonClicked() {

        // TODO: прогонять через контроллер
        showCharacterAssignDialogue();
    }

    private void showCharacterAssignDialogue() {

        Book book = mBookVocalizationViewModel.getBookLiveData().getValue();

        if (null == book) {
            showErrorMessage(new ErrorMsg(R.string.error_there_is_no_book));
            return;
        }

        CharacterAssignDialogue characterAssignDialogue = new CharacterAssignDialogue(
                book.getId(),
                book.getHeroList()
        );

        characterAssignDialogue.show(getSupportFragmentManager(), CharacterAssignDialogue.TAG);
    }


    // Нажата кнопка записи
    private void onRecordButtonClicked() {

        // TODO: прогонять через контроллер
        BookVocalizationActivityPermissionsDispatcher.showVocalizationDialogueWithPermissionCheck(this);
    }

    private void onPlayButtonClicked() {

        List<Sentence> sentenceList = mBookVocalizationViewModel.getSelectedSentences();

        List<iSoundTrack> songList = new ArrayList<>();

        for (Sentence sentence : sentenceList) {
            String filePath = getFilesDir() + "/" + sentence.getFileName();
            songList.add(new SoundTrack(
                    sentence.getId(),
                    sentence.getText(),
                    filePath
            ));
        }

        AudioPlayerService.play(getApplicationContext(), songList);
    }

    @NeedsPermission(Manifest.permission.RECORD_AUDIO)
    public void showVocalizationDialogue() {

        TextVocalizationDialogue textVocalizationDialogue = new TextVocalizationDialogue(
                mBookVocalizationViewModel.getRecodringId(),
                mBookVocalizationViewModel.getSelectedText()
        );

        textVocalizationDialogue.show(
                getSupportFragmentManager(),
                RECORDING_DIALOGUE_TAG
        );
    }


    // Разные методы
    private void resendSentenceSelectionEvent() {
        SentenceSelectionEvent sentenceSelectionEvent = mBookVocalizationViewModel.getSentenceSelectionLiveData().getValue();
        if (null != sentenceSelectionEvent)
            mToolbarController.processSentenceSelection(sentenceSelectionEvent);
    }


}