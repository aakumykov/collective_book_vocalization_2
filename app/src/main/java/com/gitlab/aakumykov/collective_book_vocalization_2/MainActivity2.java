package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.gitlab.aakumykov.collective_book_vocalization_2.character_assign_dialogue.CharacterAssignDialogue;
import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.ActivityMain2Binding;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceSelectionEvent;

public class MainActivity2 extends AppCompatActivity {

    private static final String TAG = MainActivity2.class.getSimpleName();
    private ActivityMain2Binding mViewBinding;
    private BookViewModel mBookViewModel;
    private iToolbarController mToolbarController;
    private SelectionProcessor mSelectionProcessor;
    private TextDisplayController mTextDisplayController;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prepareLayout();

        prepareBookViewModel();

        prepareToolbarController();

        prepareSelectionProcessor();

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
            showCharacterAssignDialogue();
        }
        else if (R.id.actionRecord == itemId) {

        }
        else if (R.id.actionPlay == itemId) {

        }
        else {
            return super.onOptionsItemSelected(item);
        }

        return true;
    }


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
        mToolbarController = new BasicToolbarController();
    }

    private void prepareSelectionProcessor() {
        mSelectionProcessor = new SelectionProcessor(mToolbarController);
        getLifecycle().addObserver(mSelectionProcessor);
    }

    private void prepareTextDisplayController() {
        mTextDisplayController = new TextDisplayController(
                mViewBinding.bookTextView,
                new SpansCreator(this)
        );
    }

    private void prepareLiveData() {

        mBookViewModel.getProgressMessageLiveData().observe(this, new Observer<ProgressMsg>() {
            @Override
            public void onChanged(ProgressMsg progressMessage) {
                hideErrorMessage();
                showProgressMessage(progressMessage);
            }
        });

        mBookViewModel.getErrorMessageLiveData().observe(this, new Observer<ErrorMsg>() {
            @Override
            public void onChanged(ErrorMsg errorMsg) {
                hideProgressMessage();
                showErrorMessage(errorMsg);
            }
        });

        mBookViewModel.getBookLiveData().observe(this, new Observer<BookWithNestedObjects>() {
            @Override
            public void onChanged(BookWithNestedObjects bookWithNestedObjects) {
                hideProgressMessage();
                displayBook(bookWithNestedObjects);
            }
        });

        mBookViewModel.getSentenceSelectionLiveData().observe(this, new Observer<SentenceSelectionEvent>() {
            @Override
            public void onChanged(SentenceSelectionEvent sentenceSelectionEvent) {

                // TODO: заменить на ToolbarController
                mSelectionProcessor.processSelection(sentenceSelectionEvent);

                mViewBinding.bookTextView.invalidate();
                /*displayBook(
                        mBookViewModel.getBookLiveData().getValue()
                );*/
            }
        });
    }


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

    private void displayBook(@NonNull BookWithNestedObjects bookWithNestedObjects) {

        setTitle(bookWithNestedObjects.getBook().getTitle());

        mTextDisplayController.displaySentenceList(bookWithNestedObjects.getSentenceList());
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

    private void resendSentenceSelectionEvent() {
        SentenceSelectionEvent sentenceSelectionEvent = mBookViewModel.getSentenceSelectionLiveData().getValue();
        if (null != sentenceSelectionEvent)
            mSelectionProcessor.processSelection(sentenceSelectionEvent);
    }
}