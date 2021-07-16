package com.gitlab.aakumykov.collective_book_vocalization_2.books_list;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.ContextThemeWrapper;

import com.gitlab.aakumykov.collective_book_vocalization_2.BasicActivity;
import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_add.AddBookActivity;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_show.BookShowActivity;
import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.ActivityBooksListBinding;

import java.util.List;

public class BooksListActivity extends BasicActivity {

    private static final int CODE_ADD_BOOK = 10;
    private static final int CODE_SHOW_BOOK = 20;
    private static final String TAG = BooksListActivity.class.getSimpleName();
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

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        switch (requestCode) {
            case CODE_ADD_BOOK:
                processAddBookResult(resultCode, data);
            default:
                super.onActivityResult(requestCode, resultCode, data);
        }
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.books_list, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if (R.id.actionBookAdd == item.getItemId()) {
            onAddBookClicked();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }


    private void displayBooksList(List<Book> booksList) {

        mViewBinding.booksListContainer.removeAllViews();

        for (Book book : booksList)
            mViewBinding.booksListContainer.addView( createBooksListItem(book) );
    }

    private View createBooksListItem(Book book) {

        TextView textView = new TextView( new ContextThemeWrapper(this, R.style.books_list_item) );

        /*textView.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));*/

        textView.setText(book.getTitle());

        textView.setOnClickListener(v -> onBookItemClicked(book.getId()));

        return textView;
    }

    private void onAddBookClicked() {

        startActivityForResult(
                new Intent(this, AddBookActivity.class),
                CODE_ADD_BOOK
        );
    }

    private void onBookItemClicked(@NonNull String bookId) {

        Intent intent = new Intent(this, BookShowActivity.class);
        intent.putExtra(BookShowActivity.BOOK_ID, bookId);

        startActivityForResult(intent, CODE_SHOW_BOOK);
    }

    private void processAddBookResult(int resultCode, @Nullable Intent data) {

        if (RESULT_OK == resultCode) {
            mViewModel.refreshBooksList();
        }
        else if (RESULT_CANCELED == resultCode) {
            Log.d(TAG, "Добавление книги отменено");
        }
    }

}
