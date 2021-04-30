package com.gitlab.aakumykov.collective_book_vocalization_2;

import java.util.List;

public class ArtistsLoader {

    public interface iArtistsLoadCallbacks {
        void onArtistsLoadSuccess(List<Artist> list);
        void onArtistsLoadError(List<Artist> list);
    }

    public void loadArtistsList(iArtistsLoadCallbacks callbacks) {

    }
}
