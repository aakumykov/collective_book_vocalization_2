package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public interface iBooksRepository {

    void addBook(@NonNull Book book);

    @Nullable
    BookWithNestedObjects getBookWithNestedObjects(@NonNull String bookId);

    boolean hasBook(@NonNull String bookId);
}
