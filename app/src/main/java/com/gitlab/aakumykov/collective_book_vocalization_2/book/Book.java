package com.gitlab.aakumykov.collective_book_vocalization_2.book;

import androidx.annotation.NonNull;
import androidx.room.Relation;

import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;

public class Book extends BookPOJO {

    @Relation(entity = Sentence.class, entityColumn = "bookId", parentColumn = "id")
    private List<Sentence> mSentenceList;

    @Relation(entity = Hero.class, entityColumn = "bookId", parentColumn = "id")
    private List<Hero> mHeroList;


    public Book(@NonNull String id, @NonNull String title) {
        super(id, title);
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


    public void addHero(@NonNull Hero hero) {
        mHeroList.add(hero);
    }
}
