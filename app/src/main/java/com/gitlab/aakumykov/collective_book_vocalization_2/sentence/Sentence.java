package com.gitlab.aakumykov.collective_book_vocalization_2.sentence;

import androidx.annotation.NonNull;
import androidx.room.Relation;

import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;

public class Sentence extends SentencePOJO {

    @Relation(entity = Hero.class, entityColumn = "sentenceId", parentColumn = "id")
    private Hero mHero;

    public Sentence(
            @NonNull String id,
            @NonNull String bookId,
            @NonNull String text,
            boolean isNewParagraph
    ) {
        super(id, bookId, text, isNewParagraph);
    }

    public Hero getHero() {
        return mHero;
    }

    public void setHero(Hero hero) {
        mHero = hero;
    }
}
