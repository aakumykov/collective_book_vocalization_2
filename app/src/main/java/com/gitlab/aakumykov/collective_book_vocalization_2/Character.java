package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;

public class Character implements Parcelable {

    private final String mName;
    private int mColorInt;

    public Character(@NonNull String name, @ColorInt int colorInt) {
        mName = name;
        mColorInt = colorInt;
    }

    @NonNull
    public String getName() {
        return mName;
    }

    @ColorInt
    public int getBasicColor() {
        return mColorInt;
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
        mName = in.readString();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(mName);
    }

}
