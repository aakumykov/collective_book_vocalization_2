package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.os.Bundle;
import android.view.Menu;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.ActivityMain2Binding;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceSelectionEvent;

public class MainActivity2 extends AppCompatActivity {

    private static final String TAG = MainActivity2.class.getSimpleName();
    private ActivityMain2Binding mViewBinding;
    private MainViewModel mViewModel;
    private BookController mBookController;
    private iToolbarController mToolbarController;
    private SelectionProcessor mSelectionProcessor;
    private TextDisplayController mTextDisplayController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prepareLayout();

        prepareViewModel();

        prepareBookController();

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
        return true;
    }

    private void prepareLayout() {

        mViewBinding = ActivityMain2Binding.inflate(getLayoutInflater());

        setContentView(mViewBinding.getRoot());
    }

    private void prepareViewModel() {

        MainViewModel.Factory factory = new MainViewModel.Factory(getApplication());

        mViewModel = new ViewModelProvider(this, factory).get(MainViewModel.class);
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

    private void prepareBookController() {

        if (mViewModel.hasPresenter2())
            mBookController = mViewModel.getPresenter2();
        else {
            mBookController = new BookController(getApplicationContext());
            mViewModel.storePresenter2(mBookController);
        }

        getLifecycle().addObserver(mBookController);
    }

    private void prepareLiveData() {

        mBookController.getProgressMessageLiveData().observe(this, new Observer<ProgressMsg>() {
            @Override
            public void onChanged(ProgressMsg progressMessage) {
                hideErrorMessage();
                showProgressMessage(progressMessage);
            }
        });

        mBookController.getErrorMessageLiveData().observe(this, new Observer<ErrorMsg>() {
            @Override
            public void onChanged(ErrorMsg errorMsg) {
                hideProgressMessage();
                showErrorMessage(errorMsg);
            }
        });

        mBookController.getBookLiveData().observe(this, new Observer<BookWithNestedObjects>() {
            @Override
            public void onChanged(BookWithNestedObjects bookWithNestedObjects) {
                hideProgressMessage();
                displayBook(bookWithNestedObjects);
            }
        });

        mBookController.getSentenceSelectionLiveData().observe(this, new Observer<SentenceSelectionEvent>() {
            @Override
            public void onChanged(SentenceSelectionEvent sentenceSelectionEvent) {
                mSelectionProcessor.processSelection(sentenceSelectionEvent);
                mViewBinding.bookTextView.invalidate();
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

}