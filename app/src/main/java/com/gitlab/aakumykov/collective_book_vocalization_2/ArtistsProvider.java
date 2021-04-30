package com.gitlab.aakumykov.collective_book_vocalization_2;

import java.util.ArrayList;
import java.util.List;

public class ArtistsProvider {

    private static ArtistsProvider mOurInstance;
    private List<Artist> mArtistList = new ArrayList<>();

    public static ArtistsProvider getInstance() {
        synchronized (ArtistsProvider.class) {
            if (null == mOurInstance)
                mOurInstance = new ArtistsProvider();
        }
        return mOurInstance;
    }

    public List<String> getArtistNames() {
        List<String> list = new ArrayList<>();
        for (Artist artist : mArtistList)
            list.add(artist.getName());
        return list;
    }


}
