package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.ActivityMain2Binding;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class MainActivity2 extends AppCompatActivity {

    private ActivityMain2Binding mViewBinding;
    private MainViewModel mViewModel;
    private MainPresenter2 mPresenter2;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prepareLayout();
        prepareViewModel();
        preparePresenter();
        prepareLiveData();
    }

    private void prepareLayout() {

        mViewBinding = ActivityMain2Binding.inflate(getLayoutInflater());

        setContentView(mViewBinding.getRoot());
    }

    private void prepareViewModel() {

        MainViewModel.Factory factory = new MainViewModel.Factory(getApplication());

        mViewModel = new ViewModelProvider(this, factory).get(MainViewModel.class);
    }

    private void preparePresenter() {

        if (mViewModel.hasPresenter2())
            mPresenter2 = mViewModel.getPresenter2();
        else {
            mPresenter2 = new MainPresenter2(getApplicationContext());
            mViewModel.storePresenter2(mPresenter2);
        }

        getLifecycle().addObserver(mPresenter2);
    }

    private void prepareLiveData() {

        mPresenter2.getProgressMessageLiveData().observe(this, new Observer<ProgressMsg>() {
            @Override
            public void onChanged(ProgressMsg progressMessage) {
                hideErrorMessage();
                showProgressMessage(progressMessage);
            }
        });

        mPresenter2.getErrorMessageLiveData().observe(this, new Observer<ErrorMsg>() {
            @Override
            public void onChanged(ErrorMsg errorMsg) {
                hideProgressMessage();
                showErrorMessage(errorMsg);
            }
        });

        mPresenter2.getBookLiveData().observe(this, new Observer<BookWithNestedObjects>() {
            @Override
            public void onChanged(BookWithNestedObjects bookWithNestedObjects) {
                hideProgressMessage();
                displayBook(bookWithNestedObjects);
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

        Book book = bookWithNestedObjects.getBook();
        setTitle(book.getTitle());

        StringBuilder stringBuilder = new StringBuilder();
        boolean isFirstSentence = true;

        for (Sentence sentence : bookWithNestedObjects.getSentenceList()) {
            String prefix = (sentence.isNewParagraph()) ? "\n\t" : "";
            String text = prefix + sentence.getText();

            if (isFirstSentence) {
                text = "\t" + text.trim();
                isFirstSentence = false;
            }

            stringBuilder.append(text);
        }

        mViewBinding.bookTextView.setText(stringBuilder);
    }

}