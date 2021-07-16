package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.gitlab.aakumykov.collective_book_vocalization_2.book.BookDao;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.BookPOJO;
import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.hero.HeroDao;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.SentenceDao;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.SentencePOJO;

@Database(
        version = 2,
        entities = {
                BookPOJO.class,
                SentencePOJO.class,
                Hero.class
        }
)
public abstract class BooksDatabase extends RoomDatabase {

    public abstract BookDao getBookDao();
    public abstract SentenceDao getSentenceDao();
    public abstract HeroDao getHeroDao();


    public static final Migration MIGRATION_1_2_ADD_TIMESTAMP_TO_BOOK = new Migration(1,2) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL("ALTER TABLE books ADD COLUMN timestamp INTEGER NOT NULL DEFAULT 0");
        }
    };

/*
    public static Migration MIGRATION_1_2_ADD_RECORD_ID_TO_SENTENCE = new Migration(1,2) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL("ALTER TABLE sentences ADD COLUMN recordId TEXT");
        }
    };

    public static Migration MIGRATION_2_3_ADD_GROUP_ID_TO_SENTENCE = new Migration(2,3) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL("ALTER TABLE sentences ADD COLUMN groupId TEXT");
        }
    };

    public static Migration MIGRATION_3_4_ADD_ORDER_NUM_TO_SENTENCE = new Migration(3,4) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL("ALTER TABLE sentences ADD COLUMN orderNum INTEGER NOT NULL DEFAULT 0");
        }
    };

    public static Migration MIGRATION_4_5_ADD_HERO_ID_TO_SENTENCE = new Migration(4,5) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL("ALTER TABLE sentences ADD COLUMN heroId TEXT");
        }
    };

    public static Migration MIGRATION_5_6_ADD_SENTENCE_ID_TO_HERO = new Migration(5,6) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL("ALTER TABLE heroes ADD COLUMN sentenceId TEXT default ''");
        }
    };
*/


}
