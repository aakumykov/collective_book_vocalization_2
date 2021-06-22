package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.Manifest;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.gitlab.aakumykov.audio_recorder.TextVocalizationDialogue;
import com.gitlab.aakumykov.collective_book_vocalization_2.character_assign_dialogue.CharacterAssignDialogue;
import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.ActivityMain2Binding;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceSelectionEvent;
import com.gitlab.aakumykov.uploading_service.UploadingService;

import org.jetbrains.annotations.NotNull;

import permissions.dispatcher.NeedsPermission;
import permissions.dispatcher.RuntimePermissions;

@RuntimePermissions
public class MainActivity2 extends AppCompatActivity
{
    private static final String TAG = MainActivity2.class.getSimpleName();
    public static final String RECORDING_DIALOGUE_TAG = "RECORDING_DIALOGUE";
    private ActivityMain2Binding mViewBinding;
    private BookViewModel mBookViewModel;
    private ToolbarController mToolbarController;
    private TextDisplayController mTextDisplayController;


    // "Системные" методы
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prepareLayout();

        prepareBookViewModel();

        prepareToolbarController();

        prepareTextDisplayController();

        prepareLiveData();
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

        }
        else if (R.id.actionTest == itemId) {
            UploadingService.startUploadingFile(
                    this,
                    "audio",
                    getFilesDir() + "/audio.3gp"
            );
        }
        else {
            return super.onOptionsItemSelected(item);
        }

        return true;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull @NotNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        MainActivity2PermissionsDispatcher.onRequestPermissionsResult(this, requestCode, grantResults);
    }



    // Методы первоначальной настройки
    private void prepareLayout() {

        mViewBinding = ActivityMain2Binding.inflate(getLayoutInflater());

        setContentView(mViewBinding.getRoot());
    }

    private void prepareBookViewModel() {

        BookViewModelFactory factory = new BookViewModelFactory(getApplication());

        mBookViewModel = new ViewModelProvider(this, factory).get(BookViewModel.class);

        // TODO: убрать
        mBookViewModel.setBookId("book1");

        getLifecycle().addObserver(mBookViewModel);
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

        mBookViewModel.getProgressMessageLiveData().observe(this, this::onProgressMessageLiveData);

        mBookViewModel.getErrorMessageLiveData().observe(this, this::onErrorMessageLiveData);

        mBookViewModel.getBookLiveData().observe(this, this::onBookLiveData);

        mBookViewModel.getSentenceSelectionLiveData().observe(this, this::onSelectionChangeLiveData);
    }


    // Методы реагирования на LiveData
    private void onBookLiveData(BookWithNestedObjects bookWithNestedObjects) {
        hideProgressMessage();
        displayBook(bookWithNestedObjects);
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
    private void displayBook(@NonNull BookWithNestedObjects bookWithNestedObjects) {

        setTitle(bookWithNestedObjects.getBook().getTitle());

        mTextDisplayController.displaySentenceList(bookWithNestedObjects.getSentenceList());
    }


    // Нажата кнопка назначения персонажа
    private void onArtistButtonClicked() {

        // TODO: прогонять через контроллер
        showCharacterAssignDialogue();
    }

    private void showCharacterAssignDialogue() {

        BookWithNestedObjects bookWithNestedObjects = mBookViewModel.getBookLiveData().getValue();

        if (null == bookWithNestedObjects) {
            showErrorMessage(new ErrorMsg(R.string.error_there_is_no_book));
            return;
        }

        CharacterAssignDialogue characterAssignDialogue = new CharacterAssignDialogue(
                bookWithNestedObjects.getBook().getId(),
                bookWithNestedObjects.getBook().getCharactersList()
        );

        characterAssignDialogue.show(getSupportFragmentManager(), CharacterAssignDialogue.TAG);
    }


    // Нажата кнопка записи
    private void onRecordButtonClicked() {

        // TODO: прогонять через контроллер
        MainActivity2PermissionsDispatcher.showVocalizationDialogueWithPermissionCheck(this);
    }

    @NeedsPermission(Manifest.permission.RECORD_AUDIO)
    public void showVocalizationDialogue() {

        TextVocalizationDialogue textVocalizationDialogue = new TextVocalizationDialogue(
                mBookViewModel.getRecodringId(),
                mBookViewModel.getSelectedText()
        );

        textVocalizationDialogue.show(
                getSupportFragmentManager(),
                RECORDING_DIALOGUE_TAG
        );
    }


    // Разные методы
    private void resendSentenceSelectionEvent() {
        SentenceSelectionEvent sentenceSelectionEvent = mBookViewModel.getSentenceSelectionLiveData().getValue();
        if (null != sentenceSelectionEvent)
            mToolbarController.processSentenceSelection(sentenceSelectionEvent);
    }


}