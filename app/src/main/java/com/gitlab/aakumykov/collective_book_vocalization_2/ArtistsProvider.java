package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.util.Log;

import java.util.ArrayList;
import java.util.List;

public class ArtistsProvider {

    private static final String TAG = ArtistsProvider.class.getSimpleName();
    private static final List<Artist> mArtistList = new ArrayList<>();

    static {
        ArtistsLoader.loadArtistList(new ArtistsLoader.iArtistsLoadCallbacks() {
            @Override
            public void onArtistsLoadSuccess(List<Artist> list) {
                mArtistList.addAll(list);
            }

            @Override
            public void onArtistsLoadError(String errorMsg) {
                Log.e(TAG, errorMsg);
            }
        });
    }

    public static List<String> getArtistNames() {
        List<String> list = new ArrayList<>();
        for (Artist artist : mArtistList)
            list.add(artist.getName());
        return list;
    }

}
