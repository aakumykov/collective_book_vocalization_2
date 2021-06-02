package com.gitlab.aakumykov.collective_book_vocalization_2;


import androidx.room.Embedded;
import androidx.room.Relation;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

public class BookWithNestedObjects {

    @Embedded
    private Book book;

    @Relation(entity = Sentence.class, entityColumn = "bookId", parentColumn = "id")
    private List<Sentence> sentenceList;

    @Relation(entity = java.lang.Character.class, entityColumn = "bookId", parentColumn = "id")
    private List<java.lang.Character> characterList;


    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public List<Sentence> getSentenceList() {
        return sentenceList;
    }

    public void setSentenceList(List<Sentence> sentenceList) {
        this.sentenceList = sentenceList;
    }


    public List<java.lang.Character> getCharacterList() {
        return characterList;
    }

    public void setCharacterList(List<java.lang.Character> characterList) {
        this.characterList = characterList;
    }
}
