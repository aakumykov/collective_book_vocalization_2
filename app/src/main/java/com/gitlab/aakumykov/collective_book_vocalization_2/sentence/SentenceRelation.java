package com.gitlab.aakumykov.collective_book_vocalization_2.sentence;

import androidx.room.Embedded;
import androidx.room.Relation;

import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;

public class SentenceRelation {

    @Embedded
    private Sentence mSentence;

    @Relation(entity = Hero.class, entityColumn = "heroId", parentColumn = "id")
    private Hero mHero;


    public Sentence getSentence() {
        return mSentence;
    }

    public void setSentence(Sentence sentence) {
        mSentence = sentence;
    }

}
