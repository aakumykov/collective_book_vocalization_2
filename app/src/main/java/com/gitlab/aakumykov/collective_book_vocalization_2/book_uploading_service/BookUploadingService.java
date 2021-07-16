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
import com.google.firebase.firestore.FirebaseFirestore;

public class BookUploadingService extends Service implements iBookUploadingService {

    private static final String TAG = BookUploadingService.class.getSimpleName();
    private static final MutableLiveData<UploadingState> sUploadingStateLiveData = new MutableLiveData<>();
    private final FirebaseFirestore mFirebaseFirestore = FirebaseFirestore.getInstance();
    private final CollectionReference mRootCollection = mFirebaseFirestore.collection(Config.BOOKS_DIR_NAME);


    public static LiveData<UploadingState> getUploadingStateLiveData() {
        return sUploadingStateLiveData;
    }


    @Override
    public void uploadBook(@NonNull Book book) {

        mRootCollection.document(book.getId()).set(book)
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
                .collection(Config.SENTENCES_DIR_NAME).document(sentence.getId())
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
                .collection(Config.HEROES_DIR_NAME).document(hero.getId())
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