package com.gitlab.aakumykov.collective_book_vocalization_2.book_show;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.BasicActivity;
import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.BookUploadingService;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.BookUploadingServiceBinder;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.iBookUploadingService;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.UploadingState;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.BookVocalizationActivity;
import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.ActivityBookShowBinding;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class BookShowActivity extends BasicActivity implements ServiceConnection {

    private static final String TAG = BookShowActivity.class.getSimpleName();
    public static final String BOOK_ID = "BOOK_ID";
    private static final int CODE_VOCALIZE_BOOK = 10;

    private ActivityBookShowBinding mViewBinding;
    private BookShowViewModel mViewModel;
    private iBookUploadingService mBookUploadingService;
    private Book mCurrentBook;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mViewBinding = ActivityBookShowBinding.inflate(getLayoutInflater());
        setContentView(mViewBinding.getRoot());

        setPageTitle(R.string.BOOK_SHOW_page_title);
        activateUpButton();

        mViewModel = BookShowViewModel.getViewModel(this, getApplication(), BookShowViewModel.class);
        mViewModel.getBookLiveData().observe(this, this::onBookLiveData);

        getLifecycle().addObserver(mViewModel);

        processIntent();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.book_show, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int itemId = item.getItemId();

        if (R.id.actionVocalize == itemId) {
            onVocalizeButtonClicked();
            return true;
        }
        else if (R.id.actionSync == itemId) {
            onSyncButtonClicked();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onServiceConnected(ComponentName name, IBinder service) {

        mBookUploadingService = ((BookUploadingServiceBinder) service).getBookUploadingService();

        mBookUploadingService.getUploadingStateLiveData().observe(this, this::onUploadingStateChanged);

        showProgressBar();

        mBookUploadingService.uploadBook(mCurrentBook);
    }

    private void onUploadingStateChanged(@NonNull UploadingState uploadingState) {

        switch (uploadingState.getUploadingState()) {
            case SUCCESS:
                hideProgressBar();
                showToast("Успех");
                unbindService(this);
                break;
            case ERROR:
                hideProgressBar();
                showToast("Ошибка");
                unbindService(this);
                break;
        }
    }

    @Override
    public void onServiceDisconnected(ComponentName name) {
        mBookUploadingService = null;
    }

    private void onVocalizeButtonClicked() {

        Intent intent = new Intent(this, BookVocalizationActivity.class);
        intent.putExtra(BookVocalizationActivity.BOOK_ID, mViewModel.getBookId());
        startActivityForResult(intent, CODE_VOCALIZE_BOOK);
    }

    private void onSyncButtonClicked() {

        bindService(
                new Intent(this, BookUploadingService.class),
                this,
                BIND_AUTO_CREATE
        );
    }

    private void processIntent() {
        mViewModel.setBookId(
                getIntent().getStringExtra(BOOK_ID)
        );
    }

    private void onBookLiveData(Book book) {
        displayBook(book);
    }

    private void displayBook(Book book) {

        mCurrentBook = book;

        setPageTitle(getString(
                R.string.BOOK_SHOW_page_title_extended,
                book.getTitle()
        ));

        mViewBinding.titleView.setText(book.getTitle());

        StringBuilder stringBuilder = new StringBuilder();

        for (Sentence sentence : book.getSentenceList()) {
            stringBuilder.append(sentence.getText());
            if (sentence.isNewParagraph())
                stringBuilder.append("\n\n");
        }

        mViewBinding.bookTextView.setText(stringBuilder.toString());
    }

    private void showProgressBar() {
        mViewBinding.progressBar.setVisibility(View.VISIBLE);
    }

    private void hideProgressBar() {
        mViewBinding.progressBar.setVisibility(View.INVISIBLE);
    }
}
