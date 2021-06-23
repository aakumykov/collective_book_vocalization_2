package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.gitlab.aakumykov.collective_book_vocalization_2.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

@Database(
        version = 1,
        entities = {
                Book.class,
                Sentence.class
        }
)
public abstract class BooksDatabase extends RoomDatabase {

    public abstract BookDao getBookDao();


}
