package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import org.jetbrains.annotations.NotNull;

public class BooksRepository implements iBooksRepository {

    private static BooksRepository sOurInstance;
    private BookDao mBookDao;


    public static BooksRepository getInstance() {
        synchronized (BooksRepository.class) {
            if (null == sOurInstance)
                sOurInstance = new BooksRepository();
            return sOurInstance;
        }
    }
    
    private BooksRepository() {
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
    public BookWithNestedObjects getBookWithNestedObjects(@NonNull @NotNull String bookId) {
        return mBookDao.getBookWithNestedObjects(bookId);
    }


    @Nullable
    private Book getBook(@NonNull String bookId) {
        return mBookDao.getBookById(bookId);
    }
}
