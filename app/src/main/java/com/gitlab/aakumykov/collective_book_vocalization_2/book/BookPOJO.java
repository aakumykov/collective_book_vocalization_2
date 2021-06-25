package com.gitlab.aakumykov.collective_book_vocalization_2.book;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "books")
public class BookPOJO {

    @NonNull @PrimaryKey private String id;
    @NonNull private String title;


    public BookPOJO(@NonNull String id, @NonNull String title) {
        this.id = id;
        this.title = title;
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


    // Классы исключений
    public static class CharacterAlreadyExistsException extends CharacterNameException { }
    public static class CharacterNameIsEmptyException extends CharacterNameException { }
    public static class CharacterNameException extends Exception { }
}
