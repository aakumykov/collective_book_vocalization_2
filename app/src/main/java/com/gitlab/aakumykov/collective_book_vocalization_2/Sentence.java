package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

import static androidx.room.ForeignKey.CASCADE;
import static androidx.room.ForeignKey.RESTRICT;

@Entity(
        tableName = "sentences",
        foreignKeys = @ForeignKey(
                entity = Book.class,
                parentColumns = "id",
                childColumns = "bookId",
                onDelete = CASCADE,
                onUpdate = RESTRICT
        )
)
public class Sentence {

    @NonNull @PrimaryKey()
    public final String id;

    @NonNull
    public String bookId;

    @NonNull
    public String text;

    private boolean isNewParagraph;


    public Sentence(@NonNull String id, @NonNull String text, @NonNull String bookId, boolean isNewParagraph) {
        this.id = id;
        this.text = text;
        this.bookId = bookId;
        this.isNewParagraph = isNewParagraph;
    }

    @NonNull @Override
    public String toString() {
        return Sentence.class.getSimpleName() + " { " +
                "text: " + getText() + "," +
                "id: " + getId() + ", " +
                "isNewParagraph: " + isNewParagraph() +
                " }";
    }

    @NonNull
    public String getId() {
        return id;
    }

    @NonNull
    public String getBookId() {
        return bookId;
    }

    public void setBookId(@NonNull String bookId) {
        this.bookId = bookId;
    }

    @NonNull
    public String getText() {
        return text;
    }

    public boolean isNewParagraph() {
        return this.isNewParagraph;
    }
}
