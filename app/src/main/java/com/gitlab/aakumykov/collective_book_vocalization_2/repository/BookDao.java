package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.BookPOJO;

@Dao
public abstract class BookDao {

    @Insert
    public abstract void insertBook(BookPOJO bookPOJO);

    @Query("SELECT * FROM books WHERE id = :bookId")
    public abstract Book getBook(String bookId);

    @Delete
    public abstract void deleteBook(BookPOJO bookPOJO);

}

