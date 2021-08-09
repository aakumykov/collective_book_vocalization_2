package com.gitlab.aakumykov.collective_book_vocalization_2.book_show;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.BasicActivity;
import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.BookVocalizationActivity;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events.ToastEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.ActivityBookShowBinding;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

public class BookShowActivity extends BasicActivity {

    public static final String BOOK_ID = "BOOK_ID";
    private static final int CODE_VOCALIZE_BOOK = 10;

    private ActivityBookShowBinding mViewBinding;
    private BookShowViewModel mViewModel;
    private final EventBus mEventBus = EventBus.getDefault();


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mViewBinding = ActivityBookShowBinding.inflate(getLayoutInflater());
        setContentView(mViewBinding.getRoot());

        setPageTitle(R.string.BOOK_SHOW_page_title);
        activateUpButton();

        mViewModel = BookShowViewModel.getViewModel(this, getApplication(), BookShowViewModel.class);
        mViewModel.getBookLiveData().observe(this, this::displayBook);

        getLifecycle().addObserver(mViewModel);

        processIntent();
    }

    @Override
    protected void onStart() {
        super.onStart();
        mEventBus.register(this);
    }

    @Override
    protected void onStop() {
        super.onStop();
        mEventBus.unregister(this);
    }

    // TODO: перенести в Application
    @Subscribe
    public void onToastEvent(@NonNull ToastEvent toastEvent) {
        showToast(toastEvent.getText());
    }

    // Нет нужды обновлять книгу в onActivityResult(), это делает ViewModel по событию ON_START.

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.book_show, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int iconId = item.getItemId();

        if (R.id.actionVocalize == item.getItemId()) {
            onVocalizeButtonClicked();
            return true;
        }
        else if (R.id.actionPlay == iconId) {
            onPlayButtonClicked();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }


    private void onVocalizeButtonClicked() {

        Intent intent = new Intent(this, BookVocalizationActivity.class);
        intent.putExtra(BookVocalizationActivity.BOOK_ID, mViewModel.getBookId());
        startActivityForResult(intent, CODE_VOCALIZE_BOOK);
    }

    private void onPlayButtonClicked() {
        mViewModel.playBook();
    }


    private void processIntent() {
        mViewModel.setBookId(
                getIntent().getStringExtra(BOOK_ID)
        );
    }

    private void displayBook(Book book) {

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
}
