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

    public static String[] getArtistNames() {
        String[] names = new String[mArtistList.size()];
        int i = 0;
        for (Artist artist : mArtistList)
            names[i++] = artist.getName();
        return names;
    }

}
