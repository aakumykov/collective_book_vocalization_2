package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.app.Application;

import androidx.room.Room;

import com.gitlab.aakumykov.collective_book_vocalization_2.books_repository.room.BooksDatabase;

public class App extends Application {

    private static App self;

    @Override
    public void onCreate() {
        super.onCreate();

        self = this;
    }

    public static App getInstance() {
        return self;
    }

    public BooksDatabase getBooksDatabase() {
        return Room
                .databaseBuilder(
                        getApplicationContext(),
                        BooksDatabase.class,
                        "books_database"
                )
                .allowMainThreadQueries()
                .fallbackToDestructiveMigrationOnDowngrade()
                .addMigrations(
                        BooksDatabase.MIGRATION_1_2_CHARACTERS_TABLE,
                        BooksDatabase.MIGRATION_2_3_BOOK_ID_IN_CHARACTERS_TABLE,
                        BooksDatabase.MIGRATION_3_4_BOOK_ID_AS_FOREIGN_KEY,
                        BooksDatabase.MIGRATION_4_5_SENTENCES_TABLE,
                        BooksDatabase.MIGRATION_5_6_SENTENCES_LIST_IN_BOOK_ENTITY,
                        BooksDatabase.MIGRATION_6_7_IS_NEW_PARAGRAPH_PROPERTY_OF_SENTENCE

                )
                .build();
    }
}
