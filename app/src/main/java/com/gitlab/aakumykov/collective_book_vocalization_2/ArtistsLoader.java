package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.util.Log;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class ArtistsLoader {

    public interface iArtistsLoadCallbacks {
        void onArtistsLoadSuccess(List<Artist> list);
        void onArtistsLoadError(String errorMsg);
    }

    private static final String TAG = ArtistsLoader.class.getSimpleName();

    public static void loadArtistList(iArtistsLoadCallbacks callbacks) {
        FirebaseFirestore.getInstance()
                .collection("/vocalized_books")
                .document("artists")
                .collection("/list")
                .get()
                .addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        List<Artist> artistList = new ArrayList<>();
                        for (DocumentSnapshot documentSnapshot : queryDocumentSnapshots.getDocuments()) {
                            artistList.add(documentSnapshot.toObject(Artist.class));
                        }
                        callbacks.onArtistsLoadSuccess(artistList);
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        String errorMsg = e.getMessage();
                        callbacks.onArtistsLoadError(errorMsg);
                        Log.e(TAG, errorMsg, e);
                    }
                });
    }
}
