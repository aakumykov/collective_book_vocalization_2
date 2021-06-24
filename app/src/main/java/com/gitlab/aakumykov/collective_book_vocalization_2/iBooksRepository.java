package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public interface iBooksRepository {

    void addBook(@NonNull Book book);
    void removeBook(@NonNull Book book);
    boolean hasBook(@NonNull String bookId);

    @Nullable
    BookWithNestedObjects getBookWithNestedObjects(@NonNull String bookId);

    void updateSentence(@NonNull Sentence sentence);

}
