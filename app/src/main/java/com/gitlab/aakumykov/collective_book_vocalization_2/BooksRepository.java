package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import org.jetbrains.annotations.NotNull;

public class BooksRepository implements iBooksRepository {



    @Override
    public void addBook(@NonNull @NotNull Book book) {

    }

    @Nullable @Override
    public Book getBook(@NonNull @NotNull String bookId) {
        return null;
    }

    @Override
    public void removeBook(@NonNull @NotNull String bookId) {

    }

    @Override
    public boolean hasBook(@NonNull @NotNull String bookId) {
        return false;
    }
}
