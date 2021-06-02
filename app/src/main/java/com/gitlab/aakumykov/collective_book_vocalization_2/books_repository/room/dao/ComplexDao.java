package com.gitlab.aakumykov.collective_book_vocalization_2.books_repository.room.dao;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.gitlab.aakumykov.collective_book_vocalization_2.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.BookWithNestedObjects;
import com.gitlab.aakumykov.collective_book_vocalization_2.Character;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;


@Dao
public abstract class ComplexDao {

    // Книга с предложениями и персонажами
    @Transaction
    public void insertBookWithNestedObjects(Book book) {

        insertBook(book);

        for (Character character : book.getCharacterList())
            insertCharacter(character);

        for (Sentence sentence : book.getSentenceList())
            insertSentence(sentence);
    }

    @Transaction
    public void updateBookWithNestedObjects(Book book) {

        updateBook(book);

        for (Character character : book.getCharacterList())
            if (hasCharacter(character))
                updateCharacter(character);
            else
                insertCharacter(character);

        for (Sentence sentence : book.getSentenceList())
            if (hasSentence(sentence))
                updateSentence(sentence);
            else
                insertSentence(sentence);

    }

    @Transaction
    @Query("SELECT * FROM books WHERE id = :bookId")
    public abstract BookWithNestedObjects getBookWithNestedObjects(String bookId);


    // Книга
    @Insert abstract void insertBook(Book book);
    @Update abstract void updateBook(Book book);
    @Delete abstract void deleteBook(Book book);


    // Персонажи
    @Nullable @Query("SELECT * FROM characters WHERE id = :id")
    abstract Character getCharacter(String id);

    boolean hasCharacter(@NonNull Character character) {
        Character existingCharacter = getCharacter(character.getId());
        return (null != existingCharacter);
    }

    @Insert abstract void insertCharacter(Character character);

    @Update abstract void updateCharacter(Character character);

    @Delete abstract void deleteCharacter(Character character);


    // Предложения
    @Nullable
    @Query("SELECT * FROM sentences WHERE id = :id")
    abstract Sentence getSentence(String id);

    boolean hasSentence(@NonNull Sentence sentence) {
        Sentence existingSentence = getSentence(sentence.getId());
        return (null != existingSentence);
    }

    @Insert abstract void insertSentence(Sentence sentence);

    @Update abstract void updateSentence(Sentence sentence);
}
