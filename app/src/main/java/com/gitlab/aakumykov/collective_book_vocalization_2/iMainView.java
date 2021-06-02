package com.gitlab.aakumykov.collective_book_vocalization_2;

import java.util.List;

public interface iMainView {
    void showCharacterAssignDialogue(List<Character> charactersList);
    void showRecordingDialogue();

    void showCancelDialogue(int messageId, iCancelDialogueCallbacks callbacks);
}
