package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.App;
import com.gitlab.aakumykov.collective_book_vocalization_2.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.BookWithNestedObjects;
import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import org.jetbrains.annotations.NotNull;

public class BooksRepository implements iBooksRepository {

    private static BooksRepository sOurInstance;
    private final BookDao mBookDao;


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
    public void removeBook(@NonNull Book book) {
        mBookDao.deleteBook(book);
    }

    @Override
    public boolean hasBook(@NonNull String bookId) {
        @Nullable Book book = getBook(bookId);
        return (null != book);
    }


    @Override
    public void addCharacter(@NonNull Hero hero) {
        mBookDao.insertCharacter(hero);
    }

    @Override
    public void removeCharacter(@NonNull Hero hero) {
        mBookDao.deleteCharacter(hero);
    }

    @Override
    public void updateCharacter(@NonNull Hero hero) {
        mBookDao.updateCharacter(hero);
    }


    @Override
    public void updateSentence(@NonNull Sentence sentence) {
        mBookDao.updateSentence(sentence);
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
