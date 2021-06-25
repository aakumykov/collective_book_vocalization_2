package com.gitlab.aakumykov.collective_book_vocalization_2.book;

import android.text.TextUtils;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.ArrayList;
import java.util.List;

@Entity(tableName = "books")
public class BookPOJO {

    @NonNull @PrimaryKey
    private String id;

    @NonNull
    private String title;

    @Ignore
    private List<Sentence> mSentenceList;

    @Ignore
    private List<Hero> mHeroList;


    public BookPOJO() {
    }

    public BookPOJO(@NonNull String id, @NonNull String title) {

        this.id = id;

        this.title = title;

        mSentenceList = new ArrayList<>();

        mHeroList = new ArrayList<>();

        // Требуется именно такой способ создания списка-заглушки,
        // так как просто Arrays.asList() выдаёт неизменяемый список.
        /*mCharactersList = new ArrayList(Arrays.asList(

                new Hero(UUID.randomUUID().toString(), this.id, "Автор", ColorUtils.HSLToColor(new float[]{0,0.5f,0.5f})),

                new Hero(UUID.randomUUID().toString(), this.id, "Мишка", ColorUtils.HSLToColor(new float[]{25,0.5f,0.5f})),

                new Hero(UUID.randomUUID().toString(), this.id, "Я", ColorUtils.HSLToColor(new float[]{55,0.5f,0.5f})),

                new Hero(UUID.randomUUID().toString(), this.id, "Жёлтый", ColorUtils.HSLToColor(new float[]{115,0.5f,0.5f})),

                new Hero(UUID.randomUUID().toString(), this.id, "Жёлтенький", ColorUtils.HSLToColor(new float[]{180,0.5f,0.5f})),

                new Hero(UUID.randomUUID().toString(), this.id, "Витя", ColorUtils.HSLToColor(new float[]{220,0.5f,0.5f})),

                new Hero(UUID.randomUUID().toString(), this.id, "Коля", ColorUtils.HSLToColor(new float[]{265,0.5f,0.5f}))
        ));*/
    }


    @NonNull
    public String getId() {
        return id;
    }


    @NonNull
    public String getTitle() {
        return title;
    }

    public void setTitle(@NonNull String title) {
        this.title = title;
    }


    public void setHeroList(List<Hero> heroList) {
        mHeroList.clear();
        mHeroList.addAll(heroList);
    }

    public List<Hero> getHeroList() {
        return mHeroList;
    }


    public void addHero(Hero hero) throws CharacterNameException {

        if (TextUtils.isEmpty(hero.getName()))
            throw new CharacterNameIsEmptyException();

        if (mHeroList.contains(hero))
            throw new CharacterAlreadyExistsException();

        mHeroList.add(hero);
    }


    public void setSentenceList(List<Sentence> sentenceList) {
        mSentenceList.clear();
        mSentenceList.addAll(sentenceList);
    }

    public List<Sentence> getSentenceList() {
        return mSentenceList;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    // Классы исключений
    public static class CharacterAlreadyExistsException extends CharacterNameException { }
    public static class CharacterNameIsEmptyException extends CharacterNameException { }
    public static class CharacterNameException extends Exception { }
}
