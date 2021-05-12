package com.gitlab.aakumykov.collective_book_vocalization_2;

public class Artist {

    private final String mKey;
    private final String mName;

    public Artist(String key, String name) {
        mKey = key;
        mName = name;
    }

    public String getKey() {
        return mKey;
    }

    public String getName() {
        return mName;
    }
}
