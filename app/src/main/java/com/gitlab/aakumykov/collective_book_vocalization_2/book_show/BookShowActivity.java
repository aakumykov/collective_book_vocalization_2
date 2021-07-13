package com.gitlab.aakumykov.collective_book_vocalization_2.book_show;

import android.os.Bundle;

import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.BasicActivity;
import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.ActivityBookShowBinding;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class BookShowActivity extends BasicActivity {

    public static final String BOOK_ID = "BOOK_ID";
    private ActivityBookShowBinding mViewBinding;
    private BookShowViewModel mViewModel;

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

    private void processIntent() {
        mViewModel.setBookId(
                getIntent().getStringExtra(BOOK_ID)
        );
    }

    private void displayBook(Book book) {

        mViewBinding.titleView.setText(book.getTitle());

        StringBuilder stringBuilder = new StringBuilder();

        for (Sentence sentence : book.getSentenceList()) {
            stringBuilder.append(sentence.getText());
            if (sentence.isNewParagraph())
                stringBuilder.append("\n");
        }

        mViewBinding.bookTextView.setText(stringBuilder.toString());
    }
}
