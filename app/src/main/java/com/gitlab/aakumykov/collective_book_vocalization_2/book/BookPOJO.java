package com.gitlab.aakumykov.collective_book_vocalization_2.book;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.Date;

@Entity(tableName = "books")
public class BookPOJO {

    @NonNull @PrimaryKey private String id;
    @NonNull private String title;
    private long timestamp = 0L;


    public BookPOJO() {
    }


    public BookPOJO(@NonNull String id, @NonNull String title) {
        this.id = id;
        this.title = title;

        if (0 == this.timestamp)
            timestamp = new Date().getTime();
    }


    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }


    @NonNull
    public String getTitle() {
        return title;
    }

    public void setTitle(@NonNull String title) {
        this.title = title;
    }


    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }


    // Классы исключений
    public static class CharacterAlreadyExistsException extends CharacterNameException { }
    public static class CharacterNameIsEmptyException extends CharacterNameException { }
    public static class CharacterNameException extends Exception { }
}
