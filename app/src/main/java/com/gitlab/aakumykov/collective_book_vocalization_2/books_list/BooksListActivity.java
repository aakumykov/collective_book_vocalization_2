package com.gitlab.aakumykov.collective_book_vocalization_2.books_list;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.view.ContextThemeWrapper;

import com.gitlab.aakumykov.collective_book_vocalization_2.BasicActivity;
import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.ActivityBooksListBinding;

import java.util.List;

public class BooksListActivity extends BasicActivity {

    private ActivityBooksListBinding mViewBinding;
    private BooksListViewModel mViewModel;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mViewBinding = ActivityBooksListBinding.inflate(getLayoutInflater());
        setContentView(mViewBinding.getRoot());

        setPageTitle(R.string.BOOKS_LIST_page_title);

        mViewModel = BooksListViewModel.getViewModel(this, getApplication(), BooksListViewModel.class);
        mViewModel.getBooksListLiveData().observe(this, this::displayBooksList);

        getLifecycle().addObserver(mViewModel);
    }




    private void displayBooksList(List<Book> booksList) {

        mViewBinding.booksListContainer.removeAllViews();

        for (Book book : booksList)
            mViewBinding.booksListContainer.addView( createBooksListItem(book) );
    }

    private View createBooksListItem(Book book) {

        TextView textView = new TextView( new ContextThemeWrapper(this, R.style.books_list_item) );

        textView.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        textView.setText(book.getTitle());

        return textView;
    }

}
