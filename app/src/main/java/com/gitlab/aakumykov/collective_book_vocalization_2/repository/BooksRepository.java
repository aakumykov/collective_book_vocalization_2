package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.App;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.BookDao;
import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.hero.HeroDao;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.SentenceDao;

import java.util.List;

public class BooksRepository implements iBooksRepository {

    private final BookDao mBookDao;
    private final SentenceDao mSentenceDao;
    private final HeroDao mHeroDao;

    private static BooksRepository sOurInstance;
    public static BooksRepository getInstance() {
        synchronized (BooksRepository.class) {
            if (null == sOurInstance)
                sOurInstance = new BooksRepository();
            return sOurInstance;
        }
    }


    private BooksRepository() {
        mBookDao = App.getInstance().getBooksDatabase().getBookDao();
        mSentenceDao = App.getInstance().getBooksDatabase().getSentenceDao();
        mHeroDao = App.getInstance().getBooksDatabase().getHeroDao();
    }


    // Книга
    @Override
    public void addBook(@NonNull Book book) {

        mBookDao.insertBookPOJO(book);

        // Предложения сохраняю вместе с книгой, а героев нет, так как
        // они сохраняются сразу, по мере создания.
        mSentenceDao.insertSentenceList(book.getSentenceList());
    }

    @Override
    public boolean hasBook(@NonNull String bookId) {
        return (null != mBookDao.getBook(bookId));
    }

    @Nullable
    public Book getBook(@NonNull String bookId) {

        @Nullable Book book = mBookDao.getBook(bookId);
        if (null == book)
            return null;

        book.setSentenceList(book.getSentenceList());

        book.setHeroList(book.getHeroList());

        return book;
    }

    @Override
    public List<Book> getBooksList() {
        return mBookDao.listBooks();
    }

    // TODO: настроить каскадное удаление средствами Room
    @Override
    public void removeBook(@NonNull Book book) {
        mBookDao.deleteBookPOJO(book);
    }


    // Герой книги
    @Override
    public void addHero(@NonNull Hero hero) {
        mHeroDao.insertHero(hero);
    }

    @Override
    public void removeHero(@NonNull Hero hero) {
        mHeroDao.deleteHero(hero);
    }

    @Override
    public void updateHero(@NonNull Hero hero) {
        mHeroDao.updateHero(hero);
    }


    // Предложения книги
    @Override
    public void updateSentence(@NonNull Sentence sentence) {
        mSentenceDao.updateSentencePOJO(sentence);
    }

}
