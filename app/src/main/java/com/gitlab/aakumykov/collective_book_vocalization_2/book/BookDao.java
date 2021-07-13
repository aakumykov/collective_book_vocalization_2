package com.gitlab.aakumykov.collective_book_vocalization_2.book;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public abstract class BookDao {

    @Insert
    public abstract void insertBookPOJO(BookPOJO bookPOJO);

    @Query("SELECT * FROM books WHERE id = :bookId")
    public abstract Book getBook(String bookId);

    @Delete
    public abstract void deleteBookPOJO(BookPOJO bookPOJO);

    @Query("SELECT * FROM books")
    public abstract List<Book> listBooks();

    @Query("SELECT * FROM books")
    public abstract LiveData<List<Book>> listBooksAsLiveData();
}

