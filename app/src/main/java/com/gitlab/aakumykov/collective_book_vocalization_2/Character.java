package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

import static androidx.room.ForeignKey.CASCADE;
import static androidx.room.ForeignKey.RESTRICT;

@Entity(
        tableName = "characters",
        foreignKeys = @ForeignKey(
                entity = Book.class,
                parentColumns = "id",
                childColumns = "bookId",
                onDelete = CASCADE,
                onUpdate = RESTRICT
        )
)
public class Character implements Parcelable {

    @NonNull
    @PrimaryKey
    private String id;

    @NonNull
    private final String name;

    @NonNull
    private final String bookId;

    private int colorInt;


    public Character(@NonNull String id, @NonNull String name, @ColorInt int colorInt, @NonNull String bookId) {
        this.id = id;
        this.name = name;
        this.colorInt = colorInt;
        this.bookId = bookId;
    }


    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    @NonNull
    public String getBookId() {
        return bookId;
    }

    @NonNull
    public String getName() {
        return name;
    }

    @ColorInt
    public int getBasicColor() {
        return colorInt;
    }


    @NonNull
    @Override
    public String toString() {
        return Character.class.getSimpleName() + " { " + getName() + " }";
    }


    // Parcelable
    public static final Creator<Character> CREATOR = new Creator<Character>() {
        @Override
        public Character createFromParcel(Parcel in) {
            return new Character(in);
        }

        @Override
        public Character[] newArray(int size) {
            return new Character[size];
        }
    };

    protected Character(Parcel in) {
        name = in.readString();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(name);
    }

}
