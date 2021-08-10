package com.gitlab.aakumykov.collective_book_vocalization_2.book;

import androidx.annotation.NonNull;
import androidx.room.Relation;

import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.SentencePOJO;

import java.util.List;
import java.util.UUID;

public class Book extends BookPOJO {

    // TODO: инициализировать mSentenceList и mHeroList

    // Важно: список из элементов Sentence, но в @Relation используется SentencePOJO.
    @Relation(entity = SentencePOJO.class, entityColumn = "bookId", parentColumn = "id")
    private List<Sentence> mSentenceList;

    @Relation(entity = Hero.class, entityColumn = "bookId", parentColumn = "id")
    private List<Hero> mHeroList;


    public Book(@NonNull String id, @NonNull String title) {
        super(id, title);
    }

    public static String generateBookId() {
        return UUID.randomUUID().toString();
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

    @NonNull @Override
    public String toString() {
        return Book.class.getSimpleName() + " { " +
                "title: " + getTitle() +
                ", sentence count: " + getSentenceCount() +
                " }";
    }

    private int getSentenceCount() {
        return (null != mSentenceList) ? mSentenceList.size() : 0;
    }
}
