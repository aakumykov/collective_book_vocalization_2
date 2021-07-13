package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.new_character_dialogue.events;

import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;

public class NewBookHeroAddingEvent {

    private Hero mName;

    public NewBookHeroAddingEvent(Hero name) {
        mName = name;
    }

    public Hero getHero() {
        return mName;
    }
}
