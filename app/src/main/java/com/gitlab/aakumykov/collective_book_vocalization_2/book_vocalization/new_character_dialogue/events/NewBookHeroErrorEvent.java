package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.new_character_dialogue.events;

public class NewBookHeroErrorEvent {

    private String mErrorMsg;

    public NewBookHeroErrorEvent(String errorMsg) {
        mErrorMsg = errorMsg;
    }

    public String getErrorMsg() {
        return mErrorMsg;
    }
}
