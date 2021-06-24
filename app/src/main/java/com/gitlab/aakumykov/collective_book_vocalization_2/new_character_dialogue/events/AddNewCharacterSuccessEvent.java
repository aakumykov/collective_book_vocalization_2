package com.gitlab.aakumykov.collective_book_vocalization_2.new_character_dialogue.events;

import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;

public class AddNewCharacterSuccessEvent {

    private Hero mHero;

    public AddNewCharacterSuccessEvent(Hero hero) {
        mHero = hero;
    }

    public Hero getCharacter() {
        return mHero;
    }
}
