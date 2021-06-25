package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.App;
import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.BookRelation;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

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
        return (null != mBookDao.getBookRelation(bookId));
    }

    @Nullable
    public Book getBook(@NonNull String bookId) {

        @Nullable BookRelation bookRelation = mBookDao.getBookRelation(bookId);
        if (null == bookRelation)
            return null;

        Book book = bookRelation.getBook();

        book.setSentenceList(bookRelation.getSentenceList());

        book.setHeroList(bookRelation.getHeroList());

        return book;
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


}
