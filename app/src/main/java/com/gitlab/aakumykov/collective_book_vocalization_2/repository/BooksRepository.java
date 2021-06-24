package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.App;
import com.gitlab.aakumykov.collective_book_vocalization_2.BareBook;
import com.gitlab.aakumykov.collective_book_vocalization_2.Book;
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
    public void addBook(@NonNull BareBook bareBook) {
        mBookDao.insertBook(bareBook);
    }

    @Override
    public void removeBook(@NonNull BareBook bareBook) {
        mBookDao.deleteBook(bareBook);
    }

    @Override
    public boolean hasBook(@NonNull String bookId) {
        @Nullable BareBook bareBook = getBook(bookId);
        return (null != bareBook);
    }


    @Override
    public void addHero(@NonNull Hero hero) {
        mBookDao.insertCharacter(hero);
    }

    @Override
    public void removeHero(@NonNull Hero hero) {
        mBookDao.deleteCharacter(hero);
    }

    @Override
    public void updateHero(@NonNull Hero hero) {
        mBookDao.updateCharacter(hero);
    }


    @Override
    public void updateSentence(@NonNull Sentence sentence) {
        mBookDao.updateSentence(sentence);
    }


    @Nullable @Override
    public Book getBookWithNestedObjects(@NonNull @NotNull String bookId) {
        return mBookDao.getBookWithNestedObjects(bookId);
    }


    @Nullable
    private BareBook getBook(@NonNull String bookId) {
        return mBookDao.getBookById(bookId);
    }
}
