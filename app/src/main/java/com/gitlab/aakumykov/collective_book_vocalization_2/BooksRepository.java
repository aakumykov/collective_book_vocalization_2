package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class BooksRepository implements iBooksRepository {

    private BookDao mBookDao;

    
    public BooksRepository() {
        mBookDao = App.getInstance().getBooksDatabase().getBookDao();
    }


    @Override
    public void addBook(@NonNull Book book) {
        mBookDao.insertBook(book);
    }

    @Nullable @Override
    public Book getBook(@NonNull String bookId) {
        return mBookDao.getBookById(bookId);
    }

    @Override
    public void removeBook(@NonNull Book book) {
        mBookDao.deleteBook(book);
    }

    @Override
    public boolean hasBook(@NonNull String bookId) {
        @Nullable Book book = getBook(bookId);
        return (null != book);
    }
}
