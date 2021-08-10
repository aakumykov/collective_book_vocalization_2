package com.gitlab.aakumykov.collective_book_vocalization_2.sentence;

import androidx.annotation.NonNull;
import androidx.room.Ignore;
import androidx.room.Relation;

import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.eSentenceMode;
import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;
import com.google.firebase.firestore.Exclude;

public class Sentence extends SentencePOJO {

    @Relation(entity = Hero.class, entityColumn = "id", parentColumn = "heroId")
    public Hero mHero;


    public Sentence (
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


    @Exclude @Ignore @NonNull @Override
    public String toString() {

        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append(Sentence.class.getSimpleName());
        stringBuilder.append(" { ");

//        stringBuilder.append("sentenceMode: ");
        stringBuilder.append(getSentenceMode());

//        stringBuilder.append(", isNewParagraph: ");
//        stringBuilder.append(isNewParagraph());

//        stringBuilder.append(", hero: ");
//        stringBuilder.append(getHero());

//        stringBuilder.append("order: ");
//        stringBuilder.append(getOrderNum());

//        stringBuilder.append(", isSelected: ");
//        stringBuilder.append(isSelected());

        stringBuilder.append(", text: ");
        stringBuilder.append(getText());

//        stringBuilder.append(", id: ");
//        stringBuilder.append(getId());

        stringBuilder.append(" }");

        return stringBuilder.toString();
    }


    public void assignHero(@NonNull Hero hero) {
        setHero(hero);
        setHeroId(hero.getId());
        setSentenceMode(eSentenceMode.ASSIGNED);
    }
}
