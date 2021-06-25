package com.gitlab.aakumykov.collective_book_vocalization_2.new_character_dialogue.events;

import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;

public class NewBookHeroSuccessEvent {

    private Hero mHero;

    public NewBookHeroSuccessEvent(Hero hero) {
        mHero = hero;
    }

    public Hero getCharacter() {
        return mHero;
    }
}
