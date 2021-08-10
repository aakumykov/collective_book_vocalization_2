package com.gitlab.aakumykov.collective_book_vocalization_2.sentence;

import androidx.annotation.NonNull;
import androidx.room.Relation;

import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.eSentenceMode;
import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;

public class Sentence extends SentencePOJO {

    // Конструктор
    public Sentence (
            @NonNull String id,
            @NonNull String bookId,
            @NonNull String text,
            boolean isNewParagraph
    ) {
        super(id, bookId, text, isNewParagraph);
    }


    // Персонаж
    @Relation(entity = Hero.class, entityColumn = "id", parentColumn = "heroId")
    public Hero mHero;

//    @TypeConverters({HeroTypeConverter.class})
    public Hero getHero() {
        return mHero;
    }

    public void setHero(Hero hero) {
        mHero = hero;
    }

    public void assignHero(@NonNull Hero hero) {
        setHero(hero);
        setHeroId(hero.getId());
        setSentenceMode(eSentenceMode.ASSIGNED);
    }


    //
    @NonNull @Override
    public String toString() {

        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append(Sentence.class.getSimpleName());
        stringBuilder.append(" { ");

        stringBuilder.append( isNewParagraph() ? "@NEW_PARAGRAPH@, " : "" );

//        stringBuilder.append("sentenceMode: ");
        stringBuilder.append(getSentenceMode());

//        stringBuilder.append(", isNewParagraph: ");
//        stringBuilder.append( isNewParagraph() );

//        stringBuilder.append(", hero: ");
//        stringBuilder.append(getHero());

//        stringBuilder.append("order: ");
//        stringBuilder.append(getOrderNum());

//        stringBuilder.append(", isSelected: ");
//        stringBuilder.append(isSelected());

        stringBuilder.append(", text: ");
        stringBuilder.append("|");
        stringBuilder.append(getText());
        stringBuilder.append("|");

//        stringBuilder.append(", id: ");
//        stringBuilder.append(getId());

        stringBuilder.append(" }");

        return stringBuilder.toString();
    }

}
