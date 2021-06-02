package com.gitlab.aakumykov.collective_book_vocalization_2.books_repository.room.dao;

import androidx.annotation.Nullable;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.gitlab.aakumykov.collective_book_vocalization_2.Book;

import java.util.List;


@Dao
public interface BookDao {

    @Query("SELECT * FROM books")
    List<Book> getBooksList();

    @Nullable
    @Query("SELECT * FROM books WHERE id = :id")
    Book getBookById(String id);

    @Insert
    void insertBook(Book book);

    @Update
    void updateBook(Book book);

    @Delete
    void removeBook(Book book);
}
