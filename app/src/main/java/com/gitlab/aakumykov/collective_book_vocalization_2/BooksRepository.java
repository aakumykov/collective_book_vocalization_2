package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import org.jetbrains.annotations.NotNull;

public class BooksRepository implements iBooksRepository {

    // TODO: сделать singleton-ом

    private BookDao mBookDao;

    
    public BooksRepository() {
        mBookDao = App.getInstance().getBooksDatabase().getBookDao();
    }


    @Override
    public void addBook(@NonNull Book book) {
        mBookDao.insertBook(book);
    }

    @Override
    public boolean hasBook(@NonNull String bookId) {
        @Nullable Book book = getBook(bookId);
        return (null != book);
    }

    @Nullable @Override
    public Book getBook(@NonNull String bookId) {
        return mBookDao.getBookById(bookId);
    }

    @Nullable @Override
    public BookWithNestedObjects getBookWithNestedObjects(@NonNull @NotNull String bookId) {
        return mBookDao.getBookWithNestedObjects(bookId);
    }

}
