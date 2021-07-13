package com.gitlab.aakumykov.collective_book_vocalization_2.book_add;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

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
    private Menu mMenu;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mViewBinding = ActivityBookAddBinding.inflate(getLayoutInflater());
        setContentView(mViewBinding.getRoot());

        setPageTitle(R.string.ADD_BOOK_PAGE_title);
        activateUpButton();

        mBookViewModel = AddBookViewModel.getViewModel(this, getApplication(), AddBookViewModel.class);

        mBookViewModel.getPageStateLiveData().observe(this, this::applyPageState);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        mMenu = menu;
        getMenuInflater().inflate(R.menu.add_book, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int itemId = item.getItemId();

        if (R.id.actionSaveBook == itemId) {
            onSaveButtonClicked();
            return true;
        }
        else if (android.R.id.home == itemId) {
            onBackPressed();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onBackPressed() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.ADD_BOOK_PAGE_cancel_dialog_title)
                .setMessage(R.string.ADD_BOOK_PAGE_cancel_dialog_message)
                .setPositiveButton(R.string.ADD_BOOK_PAGE_cancel_dialog_yes_button, (dialog, which) -> finishWithCancelled())
                .setNegativeButton(R.string.ADD_BOOK_PAGE_cancel_dialog_no_button, (dialog, which) -> {

                })
                .create()
                .show();
    }


    private void onSaveButtonClicked() {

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
        finishWithSuccess();
    }

    private void setErrorPageState() {
        showToast(R.string.error);
        enableForm();
        hideProgressSpinner();
    }


    private void disableForm() {
        mViewBinding.titleInput.setEnabled(false);
        mViewBinding.textInput.setEnabled(false);
        mMenu.findItem(R.id.actionSaveBook).setEnabled(false);
    }

    private void enableForm() {
        mViewBinding.titleInput.setEnabled(true);
        mViewBinding.textInput.setEnabled(true);
        mMenu.findItem(R.id.actionSaveBook).setEnabled(true);
    }

    private void showProgressSpinner() {
        mViewBinding.progressBar.setVisibility(View.VISIBLE);
    }

    private void hideProgressSpinner() {
        mViewBinding.progressBar.setVisibility(View.GONE);
    }


    private void finishWithSuccess() {
        setResult(RESULT_OK);
        finish();
    }

    private void finishWithCancelled() {
        setResult(RESULT_CANCELED);
        finish();
    }
}
