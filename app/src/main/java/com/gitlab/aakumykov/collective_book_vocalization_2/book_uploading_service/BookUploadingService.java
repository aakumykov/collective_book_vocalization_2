package com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.gitlab.aakumykov.collective_book_vocalization_2.ExceptionUtils;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.UploadingState;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.book.BookUploadingError;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.book.BookUploadingSuccess;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.hero.HeroUploadingError;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.hero.HeroUploadingSuccess;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.sentence.SentenceUploadingError;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_uploading_service.uploading_state.sentence.SentenceUploadingSuccess;
import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.WriteBatch;

import java.util.ArrayList;
import java.util.List;

public class BookUploadingService extends Service {

    private static final String TAG = BookUploadingService.class.getSimpleName();

    private final MutableLiveData<UploadingState> sUploadingStateLiveData = new MutableLiveData<>();
    private final MutableLiveData<UploadingState> sBookLoadingLiveData = new MutableLiveData<>();
    private final MutableLiveData<List<Book>> sBooksListLiveData = new MutableLiveData<>();

    private final FirebaseFirestore mFirebaseFirestore = FirebaseFirestore.getInstance();
    private final CollectionReference mRootCollection = mFirebaseFirestore.collection(Config.BOOKS_COLLECTION_NAME);


    public void onCreate() {
        super.onCreate();
    }

    public void onDestroy() {
        super.onDestroy();
    }


    public LiveData<UploadingState> getUploadingStateLiveData() {
        return sUploadingStateLiveData;
    }

    public MutableLiveData<UploadingState> getsBookLoadingLiveData() {
        return sBookLoadingLiveData;
    }

    public MutableLiveData<List<Book>> getsBooksListLiveData() {
        return sBooksListLiveData;
    }


    public void uploadBook(@NonNull Book book) {

        DocumentReference bookDocument = mRootCollection.document(book.getId());
        CollectionReference sentencesCollection = bookDocument.collection(Config.SENTENCES_COLLECTION_NAME);
        CollectionReference heroesCollection = bookDocument.collection(Config.HEROES_COLLECTION_NAME);

        WriteBatch writeBatch = mFirebaseFirestore.batch();

        // TODO: как насчёт update ?
        writeBatch.set(bookDocument, book);

        for (Sentence sentence : book.getSentenceList()) {
            writeBatch.set(
                    sentencesCollection.document(sentence.getId()),
                    sentence
            );
        }

        for (Hero hero : book.getHeroList()) {
            writeBatch.set(
                    heroesCollection.document(hero.getId()),
                    hero
            );
        }

        writeBatch.commit()
                .addOnSuccessListener(unused -> {
                    sUploadingStateLiveData.postValue(new BookUploadingSuccess(book));
                })
                .addOnFailureListener(e -> {
                    String errorMsg = ExceptionUtils.getMessage(e);
                    Log.e(TAG, errorMsg, e);
                    sUploadingStateLiveData.postValue(new BookUploadingError(errorMsg));
                });
    }

    public void loadBook(@NonNull String bookId) {

        mRootCollection.document(bookId).get()
                .addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                        Book book = documentSnapshot.toObject(Book.class);
                        Log.d(TAG, "book: " + book);
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.e(TAG, ExceptionUtils.getMessage(e), e);
                    }
                });

    }

    public void getBooksList() {

        mRootCollection.get()
                .addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        List<Book> bookList = new ArrayList<>();
                        for (DocumentSnapshot documentSnapshot : queryDocumentSnapshots)
                            bookList.add(documentSnapshot.toObject(Book.class));
                        sBooksListLiveData.postValue(bookList);
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        String errorMsg = ExceptionUtils.getMessage(e);
                        Log.e(TAG, errorMsg, e);
                        sBookLoadingLiveData.postValue(new BookUploadingError(errorMsg));
                    }
                });
    }


    public void uploadSentence(@NonNull Sentence sentence) {

        mRootCollection.document(sentence.getBookId())
                .collection(Config.SENTENCES_COLLECTION_NAME).document(sentence.getId())
                .set(sentence)
                .addOnSuccessListener(unused -> {
                    sUploadingStateLiveData.postValue(new SentenceUploadingSuccess(sentence));
                })
                .addOnFailureListener(e -> {
                    String errorMsg = ExceptionUtils.getMessage(e);
                    Log.e(TAG, errorMsg, e);
                    sUploadingStateLiveData.postValue(new SentenceUploadingError(errorMsg, sentence));
                });
    }

    public void uploadHero(@NonNull Hero hero) {

        mRootCollection.document(hero.getBookId())
                .collection(Config.HEROES_COLLECTION_NAME).document(hero.getId())
                .set(hero)
                .addOnSuccessListener(unused -> {
                    sUploadingStateLiveData.postValue(new HeroUploadingSuccess(hero));
                })
                .addOnFailureListener(e -> {
                    String errorMsg = ExceptionUtils.getMessage(e);
                    Log.e(TAG, errorMsg, e);
                    sUploadingStateLiveData.postValue(new HeroUploadingError(errorMsg, hero));
                });
    }



    @Override public IBinder onBind(Intent intent) {
        return new BookUploadingServiceBinder(this);
    }

}