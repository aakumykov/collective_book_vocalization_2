package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.app.Application;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.room.Room;

import com.gitlab.aakumykov.collective_book_vocalization_2.repository.BooksDatabase;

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

    public static void showToast(@NonNull String text) {
        showToastReal(text);
    }

    public static void showToast(int stringResourceId) {
        String text = getInstance().getResources().getString(stringResourceId);
        showToastReal(text);
    }

    private static void showToastReal(@NonNull String text) {
        Toast.makeText(getInstance(), text, Toast.LENGTH_SHORT).show();
    }


    public BooksDatabase getBooksDatabase() {
        return Room
                .databaseBuilder(
                        getApplicationContext(),
                        BooksDatabase.class,
                        "books_database"
                )
                // TODO: убрать allowMainThreadQueries()
                .allowMainThreadQueries()
                .fallbackToDestructiveMigrationOnDowngrade()
                .addMigrations(
                        /*BooksDatabase.MIGRATION_1_2_ADD_RECORD_ID_TO_SENTENCE,
                        BooksDatabase.MIGRATION_2_3_ADD_GROUP_ID_TO_SENTENCE,
                        BooksDatabase.MIGRATION_3_4_ADD_ORDER_NUM_TO_SENTENCE,
                        BooksDatabase.MIGRATION_4_5_ADD_HERO_ID_TO_SENTENCE,
                        BooksDatabase.MIGRATION_5_6_ADD_SENTENCE_ID_TO_HERO*/
                )
                .build();
    }
}
