package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.character_assign_dialogue.events;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;

public class CharacterSelectedEvent {

    private final Hero mHero;

    public CharacterSelectedEvent(@NonNull Hero hero) {
        mHero = hero;
    }

    public Hero getCharacter() {
        return mHero;
    }
}
