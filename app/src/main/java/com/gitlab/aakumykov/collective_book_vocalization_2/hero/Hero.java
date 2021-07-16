package com.gitlab.aakumykov.collective_book_vocalization_2.hero;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity( tableName = "heroes" )
public class Hero implements Parcelable {

    @NonNull @PrimaryKey
    private String id;

    @NonNull
    private String bookId;

    /*@Nullable
    private String sentenceId;*/

    @NonNull
    private String name;

    private int colorInt;

    public Hero() {
    }

    public Hero(@NonNull String id, @NonNull String bookId, @NonNull String name, @ColorInt int colorInt) {
        this.id = id;
        this.bookId = bookId;
        this.name = name;
        this.colorInt = colorInt;
    }

    protected Hero(Parcel in) {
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
        return Hero.class.getSimpleName() + " { " +
                "name: " + name +
                ", colorInt: " + colorInt +
                ", bookId: " + bookId +
//                ", sentenceId: " + sentenceId +
                " }";
    }


    // Parcelable
    public static final Creator<Hero> CREATOR = new Creator<Hero>() {
        @Override
        public Hero createFromParcel(Parcel in) {
            return new Hero(in);
        }

        @Override
        public Hero[] newArray(int size) {
            return new Hero[size];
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


    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    public void setBookId(@NonNull String bookId) {
        this.bookId = bookId;
    }

    public void setName(@NonNull String name) {
        this.name = name;
    }

    public void setColorInt(int colorInt) {
        this.colorInt = colorInt;
    }

    @NonNull
    public String getBookId() {
        return bookId;
    }

    public int getColorInt() {
        return colorInt;
    }

    /*@Nullable
    public String getSentenceId() {
        return sentenceId;
    }

    public void setSentenceId(@Nullable String sentenceId) {
        this.sentenceId = sentenceId;
    }*/
}
