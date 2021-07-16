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
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.WriteBatch;

public class BookUploadingService extends Service implements iBookUploadingService {

    private static final String TAG = BookUploadingService.class.getSimpleName();
    private final MutableLiveData<UploadingState> sUploadingStateLiveData = new MutableLiveData<>();
    private final FirebaseFirestore mFirebaseFirestore = FirebaseFirestore.getInstance();
    private final CollectionReference mRootCollection = mFirebaseFirestore.collection(Config.BOOKS_COLLECTION_NAME);


    @Override
    public void onCreate() {
        super.onCreate();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
    }


    @Override
    public LiveData<UploadingState> getUploadingStateLiveData() {
        return sUploadingStateLiveData;
    }

    @Override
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