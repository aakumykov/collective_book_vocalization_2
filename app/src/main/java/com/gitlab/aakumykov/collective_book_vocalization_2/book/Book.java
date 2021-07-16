package com.gitlab.aakumykov.collective_book_vocalization_2.book;

import androidx.annotation.NonNull;
import androidx.room.Relation;

import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.SentencePOJO;
import com.google.firebase.firestore.Exclude;

import java.util.List;
import java.util.UUID;

public class Book extends BookPOJO {

    // Важно: список из элементов Sentence, но в @Relation используется SentencePOJO.
    @Relation(entity = SentencePOJO.class, entityColumn = "bookId", parentColumn = "id")
    private List<Sentence> mSentenceList;

    @Relation(entity = Hero.class, entityColumn = "bookId", parentColumn = "id")
    private List<Hero> mHeroList;


    public Book() {
    }

    public Book(@NonNull String id, @NonNull String title) {
        super(id, title);
    }


    public void setSentenceList(List<Sentence> mSentenceList) {
        this.mSentenceList = mSentenceList;
    }

    @Exclude
    public List<Sentence> getSentenceList() {
        return mSentenceList;
    }


    public void setHeroList(List<Hero> heroList) {
        mHeroList = heroList;
    }

    @Exclude
    public List<Hero> getHeroList() {
        return mHeroList;
    }


    public void addHero(@NonNull Hero hero) {
        mHeroList.add(hero);
    }


    public static String generateBookId() {
        return UUID.randomUUID().toString();
    }


    @NonNull @Override
    public String toString() {
        return Book.class.getSimpleName() + " { " +
                "title: " + getTitle() +
                ", sentence count: " + describeSentencesCount() +
                " }";
    }

    private String describeSentencesCount() {
        if (null == mSentenceList)
            return "null";
        else
            return String.valueOf(mSentenceList.size());
    }
}
