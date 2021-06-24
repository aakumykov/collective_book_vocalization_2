package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity( tableName = "characters" )
public class Character implements Parcelable {

    @NonNull
    @PrimaryKey
    private final String id;

    @NonNull
    private final String bookId;

    @NonNull
    private final String name;

    private int colorInt;


    public Character(@NonNull String id, @NonNull String bookId, @NonNull String name, @ColorInt int colorInt) {
        this.id = id;
        this.bookId = bookId;
        this.name = name;
        this.colorInt = colorInt;
    }

    protected Character(Parcel in) {
        id = in.readString();
        bookId = in.readString();
        name = in.readString();
        colorInt = in.readInt();
    }


    @NonNull
    public String getName() {
        return name;
    }

    @ColorInt
    public int getBasicColor() {
        return colorInt;
    }

    public void setBasicColor(int colorInt) {
        this.colorInt = colorInt;
    }


    @NonNull @Override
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

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(id);
        dest.writeString(bookId);
        dest.writeString(name);
        dest.writeInt(colorInt);
    }

}
