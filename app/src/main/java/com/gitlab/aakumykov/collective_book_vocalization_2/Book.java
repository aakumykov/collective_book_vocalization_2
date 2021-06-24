package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.room.Embedded;
import androidx.room.Relation;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

public class Book {

    @Embedded
    private BareBook mBareBook;

    @Relation(entity = Sentence.class, entityColumn = "bookId", parentColumn = "id")
    private List<Sentence> mSentenceList;

    @Relation(entity = Hero.class, entityColumn = "bookId", parentColumn = "id")
    private List<Hero> mHeroList;


    public void setBareBook(BareBook bareBook) {
        this.mBareBook = bareBook;
    }

    public BareBook getBareBook() {
        return mBareBook;
    }


    public void setSentenceList(List<Sentence> mSentenceList) {
        this.mSentenceList = mSentenceList;
    }

    public List<Sentence> getSentenceList() {
        return mSentenceList;
    }


    public List<Hero> getHeroList() {
        return mHeroList;
    }

    public void setHeroList(List<Hero> heroList) {
        mHeroList = heroList;
    }
}
