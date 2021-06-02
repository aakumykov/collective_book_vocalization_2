package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.room.RoomDatabase;

/*@Database(
        version = 1,
        entities = {
                Sentence.class
        }
)*/
public abstract class BooksDatabase extends RoomDatabase {

    abstract SentenceDao getSentenceDao();


}
