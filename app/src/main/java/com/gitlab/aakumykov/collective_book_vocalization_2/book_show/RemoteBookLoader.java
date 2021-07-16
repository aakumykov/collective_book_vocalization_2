package com.gitlab.aakumykov.collective_book_vocalization_2.book_show;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.gitlab.aakumykov.collective_book_vocalization_2.ExceptionUtils;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class RemoteBookLoader {

    private static final MutableLiveData<Book> sMutableLiveData = new MutableLiveData<>();
    private static final String TAG = RemoteBookLoader.class.getSimpleName();

    public static LiveData<Book> getLiveData() {
        return sMutableLiveData;
    }


    public static void loadBook(String bookId, BookLoadCallbacks callbacks) {

        getBookRef(bookId)
                .get()
                .addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                        Book book = documentSnapshot.toObject(Book.class);
                        if (null != book)
                            callbacks.onBookLoadSuccess(book);
                        else
                            callbacks.onBookLoadError("Book is null");
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        String errorMsg = ExceptionUtils.getMessage(e);
                        Log.e(TAG, errorMsg, e);
                        callbacks.onBookLoadError(errorMsg);
                    }
                });

    }

    public static void loadSentencesOfBook(@NonNull String bookId, SentencesLoadCallbacks callbacks) {

        getBookRef(bookId)
                .collection("sentences").get()
                .addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        List<Sentence> sentenceList = new ArrayList<>();
                        for (DocumentSnapshot documentSnapshot : queryDocumentSnapshots)
                            sentenceList.add(documentSnapshot.toObject(Sentence.class));
                        callbacks.onSentencesLoadSuccess(sentenceList);
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        String errorMsg = ExceptionUtils.getMessage(e);
                        Log.e(TAG, errorMsg, e);
                        callbacks.onSentencesLoadError(errorMsg);
                    }
                });
    }

    public static void loadHeroesOfBook(@NonNull String bookId, HeroesLoadCallbacks callbacks) {

        getBookRef(bookId)
                .collection("heroes")
                .get()
                .addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        List<Hero> heroList = new ArrayList<>();
                        for (DocumentSnapshot documentSnapshot : queryDocumentSnapshots)
                            heroList.add(documentSnapshot.toObject(Hero.class));
                        callbacks.onHeroesLoadSuccess(heroList);
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        String errorMsg = ExceptionUtils.getMessage(e);
                        Log.e(TAG, errorMsg, e);
                        callbacks.onHeroesLoadError(errorMsg);
                    }
                });
    }


    private static DocumentReference getBookRef(String bookId) {
        return FirebaseFirestore.getInstance().collection("books").document(bookId);
    }


    public interface BookLoadCallbacks {
        void onBookLoadSuccess(@NonNull Book book);
        void onBookLoadError(@NonNull String errorMsg);
    }

    public interface SentencesLoadCallbacks {
        void onSentencesLoadSuccess(@NonNull List<Sentence> sentenceList);
        void onSentencesLoadError(@NonNull String errorMsg);
    }

    public interface HeroesLoadCallbacks {
        void onHeroesLoadSuccess(@NonNull List<Hero> heroList);
        void onHeroesLoadError(@NonNull String errorMsg);
    }
}
