package com.gitlab.aakumykov.collective_book_vocalization_2.books_repository;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.App;
import com.gitlab.aakumykov.collective_book_vocalization_2.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.BookWithNestedObjects;
import com.gitlab.aakumykov.collective_book_vocalization_2.Character;
import com.gitlab.aakumykov.collective_book_vocalization_2.books_repository.room.dao.BookDao;
import com.gitlab.aakumykov.collective_book_vocalization_2.books_repository.room.dao.CharacterDao;
import com.gitlab.aakumykov.collective_book_vocalization_2.books_repository.room.dao.ComplexDao;
import com.gitlab.aakumykov.collective_book_vocalization_2.books_repository.room.dao.SentenceDao;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

public class BooksRepository implements iBooksRepository {

    private final ComplexDao mComplexDao;
    private final BookDao mBookDao;
    private final CharacterDao mCharacterDao;
    private final SentenceDao mSentenceDao;


    private BooksRepository() {

        mComplexDao = App
                .getInstance()
                .getBooksDatabase()
                .getComplexDao();

        mBookDao = App
                .getInstance()
                .getBooksDatabase()
                .getBooksDao();

        mCharacterDao = App
                .getInstance()
                .getBooksDatabase()
                .getCharacterDao();

        mSentenceDao = App
                .getInstance()
                .getBooksDatabase()
                .getSentenceDao();

        List<Book> existingBookList = mBookDao.getBooksList();

        /*if (0 == existingBookList.size()) {
            List<Book> bookList = Arrays.asList(
                    new Book("book1", "Лесные шорохи"),
                    new Book("book2", "Золото Винетту"),
                    new Book("book3", "Физика")
            );

            for (Book book : bookList)
                addBook(book);
        }*/
    }


    @Override
    public List<Book> listBooks() {
        return mBookDao.getBooksList();
    }


    @Override
    public void addBook(@NonNull Book book) {
        mComplexDao.insertBookWithNestedObjects(book);
    }


    @Override @Nullable
    public Book getBook(@NonNull String bookId) {

        Book book = mBookDao.getBookById(bookId);

        if (null == book)
            return null;

        List<Character> characterList = mCharacterDao.getCharacterList(book.getId());
        book.setCharacterList(characterList);

        return book;
    }


    @Override
    public void updateBook(@NonNull Book book) {
        mComplexDao.updateBookWithNestedObjects(book);
    }


    @Override
    public void removeBook(@NonNull Book book) {
        mBookDao.removeBook(book);
    }


    @Override
    public boolean hasBook(@NonNull String id) {
        return null != mBookDao.getBookById(id);
    }


    @Override
    public void addSentence(@NonNull Sentence sentence) {
        mSentenceDao.insertSentence(sentence);
    }


    @Override
    public void addCharacter(@NonNull Character character) {
        mCharacterDao.insertCharacter(character);
    }

    @Override
    public BookWithNestedObjects getComplexBook(@NonNull String bookId) {
        return mComplexDao.getBookWithNestedObjects(bookId);
    }


    // Singleton
    private static BooksRepository sOurInstance;
    public static BooksRepository getInstance() {
        synchronized (BooksRepository.class) {
            if (null == sOurInstance)
                sOurInstance = new BooksRepository();
        }
        return sOurInstance;
    }
    // Singleton
}
