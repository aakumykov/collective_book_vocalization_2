package com.gitlab.aakumykov.collective_book_vocalization_2;

import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;

import java.util.List;

public interface iMainView {
    void showCharacterAssignDialogue(List<Hero> charactersList);
    void showRecordingDialogue();

    void showCancelDialogue(int messageId, iCancelDialogueCallbacks callbacks);
}
