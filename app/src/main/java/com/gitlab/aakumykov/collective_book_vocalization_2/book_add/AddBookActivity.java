package com.gitlab.aakumykov.collective_book_vocalization_2.book_add;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;

import com.gitlab.aakumykov.collective_book_vocalization_2.BasicActivity;
import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.TextProcessor;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.ActivityBookAddBinding;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

public class AddBookActivity extends BasicActivity {

    private ActivityBookAddBinding mViewBinding;
    private AddBookViewModel mBookViewModel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mViewBinding = ActivityBookAddBinding.inflate(getLayoutInflater());
        setContentView(mViewBinding.getRoot());

        mViewBinding.saveButton.setOnClickListener(this::onSaveButtonClicked);
        mViewBinding.cancelButton.setOnClickListener(this::onCancelButtonClicked);

        setPageTitle(R.string.ADD_BOOK_PAGE_title);
        activateUpButton();

        mBookViewModel = AddBookViewModel.getViewModel(this, getApplication(), AddBookViewModel.class);

        mBookViewModel.getPageStateLiveData().observe(this, new Observer<ePageState>() {
            @Override
            public void onChanged(ePageState pageState) {
                applyPageState(pageState);
            }
        });
    }


    private void onSaveButtonClicked(View view) {

        boolean hasError = false;

        String title = mViewBinding.titleInput.getText().toString().trim();
        if (TextUtils.isEmpty(title)) {
            mViewBinding.titleInput.setError(getString(R.string.cannot_be_empty));
            hasError = true;
        }

        String bookText = mViewBinding.textInput.getText().toString().trim();
        if (TextUtils.isEmpty(bookText)) {
            mViewBinding.textInput.setError(getString(R.string.cannot_be_empty));
            hasError = true;
        }

        if (hasError)
            return;


        String bookId = Book.generateBookId();

        Book book = new Book(bookId, title);

        List<Sentence> sentenceList = TextProcessor.splitTextToSentences(bookText, bookId);

        book.setSentenceList(sentenceList);

        mBookViewModel.saveBook(book);
    }

    private void onCancelButtonClicked(View view) {

    }


    private void applyPageState(ePageState pageState) {

        switch (pageState) {
            case PROGRESS:
                setProgressPageState();
                break;
            case ERROR:
                setErrorPageState();
                break;
            case SUCCESS:
                setSuccessPageState();
                break;
            default:
                throw new IllegalArgumentException("Неизвестное значение pageState: "+pageState);
        }
    }

    private void setProgressPageState() {
        disableForm();
        showProgressSpinner();
    }

    private void setSuccessPageState() {

    }

    private void setErrorPageState() {
        enableForm();
        hideProgressSpinner();
    }


    private void disableForm() {
        mViewBinding.titleInput.setEnabled(false);
        mViewBinding.textInput.setEnabled(false);
        mViewBinding.saveButton.setEnabled(false);
    }

    private void enableForm() {
        mViewBinding.titleInput.setEnabled(true);
        mViewBinding.textInput.setEnabled(true);
        mViewBinding.saveButton.setEnabled(true);
    }

    private void showProgressSpinner() {
        mViewBinding.progressBar.setVisibility(View.VISIBLE);
    }

    private void hideProgressSpinner() {
        mViewBinding.progressBar.setVisibility(View.GONE);
    }
}
