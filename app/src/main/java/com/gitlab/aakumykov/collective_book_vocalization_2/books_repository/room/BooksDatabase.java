package com.gitlab.aakumykov.collective_book_vocalization_2.books_repository.room;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.gitlab.aakumykov.collective_book_vocalization_2.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.books_repository.room.dao.BookDao;
import com.gitlab.aakumykov.collective_book_vocalization_2.books_repository.room.dao.CharacterDao;
import com.gitlab.aakumykov.collective_book_vocalization_2.books_repository.room.dao.ComplexDao;
import com.gitlab.aakumykov.collective_book_vocalization_2.books_repository.room.dao.SentenceDao;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;


@Database(
        version = 7,
        entities = {
                Book.class,
                Character.class,
                Sentence.class
        }
)
public abstract class BooksDatabase extends RoomDatabase {

    public abstract ComplexDao getComplexDao();
    public abstract BookDao getBooksDao();
    public abstract CharacterDao getCharacterDao();
    public abstract SentenceDao getSentenceDao();


    public static final Migration MIGRATION_1_2_CHARACTERS_TABLE = new Migration(1,2) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL("CREATE TABLE characters (" +
                    "id TEXT PRIMARY KEY NOT NULL," +
                    "name TEXT NOT NULL" +
                    ")"
            );
        }
    };

    public static final Migration MIGRATION_2_3_BOOK_ID_IN_CHARACTERS_TABLE = new Migration(2,3) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            /*database.execSQL("CREATE TABLE characters_tmp (" +
                    "id TEXT PRIMARY KEY NOT NULL, " +
                    "name TEXT NOT NULL, " +
                    "bookId TEXT NOT NULL, " +
                    "FOREIGN KEY (bookId) REFERENCES books(id)" +
                    ")"
            );

            database.execSQL("INSERT INTO characters_tmp " +
                    "(id, name) " +
                    "SELECT id, name FROM characters"
            );

            database.execSQL("DROP TABLE characters");

            database.execSQL("ALTER TABLE characters_tmp RENAME TO characters");*/

            database.execSQL("ALTER TABLE characters ADD COLUMN bookId TEXT");
        }
    };

    public static final Migration MIGRATION_3_4_BOOK_ID_AS_FOREIGN_KEY = new Migration(3,4) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL("CREATE TABLE characters_tmp (" +
                    "id TEXT PRIMARY KEY NOT NULL, " +
                    "name TEXT NOT NULL, " +
                    "bookId TEXT NOT NULL, " +
                    "FOREIGN KEY (bookId) REFERENCES books(id)" +
                    "ON DELETE CASCADE " +
                    "ON UPDATE RESTRICT" +
                    ")"
            );

            database.execSQL("INSERT INTO characters_tmp " +
                    "(id, name, bookId) " +
                    "SELECT id, name, bookId FROM characters"
            );

            database.execSQL("DROP TABLE characters");

            database.execSQL("ALTER TABLE characters_tmp RENAME TO characters");
        }
    };

    public static final Migration MIGRATION_4_5_SENTENCES_TABLE = new Migration(4,5) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL("CREATE TABLE sentences (" +
                    "id TEXT PRIMARY KEY NOT NULL, " +
                    "bookId TEXT NOT NULL, " +
                    "text TEXT NOT NULL, " +
                    "FOREIGN KEY (bookId) REFERENCES books(id)" +
                    "ON DELETE CASCADE " +
                    "ON UPDATE RESTRICT" +
                    ")"
            );
        }
    };

    public static final Migration MIGRATION_5_6_SENTENCES_LIST_IN_BOOK_ENTITY = new Migration(5,6) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
        }
    };

    public static final Migration MIGRATION_6_7_IS_NEW_PARAGRAPH_PROPERTY_OF_SENTENCE = new Migration(6,7) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL("ALTER TABLE sentences ADD COLUMN isNewParagraph INTEGER NOT NULL DEFAULT 0");
        }
    };

}
