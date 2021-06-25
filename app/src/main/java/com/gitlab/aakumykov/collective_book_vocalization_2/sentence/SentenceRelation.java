package com.gitlab.aakumykov.collective_book_vocalization_2.sentence;

import androidx.annotation.NonNull;
import androidx.room.Relation;

import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;

public class SentenceRelation extends Sentence {

    @Relation(entity = Hero.class, entityColumn = "heroId", parentColumn = "id")
    private Hero mHero;


    public SentenceRelation(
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


    @NonNull @Override
    public String toString() {

        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append(Sentence.class.getSimpleName());
        stringBuilder.append(" { ");

        stringBuilder.append("order: ");
        stringBuilder.append(getOrderNum());

        stringBuilder.append(", isSelected: ");
        stringBuilder.append(isSelected());

        stringBuilder.append(", text: ");
        stringBuilder.append(getText());

        stringBuilder.append(", isNewParagraph: ");
        stringBuilder.append(isNewParagraph());

        stringBuilder.append(", sentenceMode: ");
        stringBuilder.append(getSentenceMode());

        stringBuilder.append(", id: ");
        stringBuilder.append(getId());

        stringBuilder.append(" }");

        return stringBuilder.toString();
    }
}
