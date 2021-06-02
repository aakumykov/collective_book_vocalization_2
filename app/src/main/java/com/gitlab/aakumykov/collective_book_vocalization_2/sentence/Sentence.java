package com.gitlab.aakumykov.collective_book_vocalization_2.sentence;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.Character;
import com.gitlab.aakumykov.collective_book_vocalization_2.eSentenceMode;
import com.google.firebase.firestore.Exclude;

public class Sentence {

    private final String mKey;
    private final String mText;
    private final boolean mIsNewParagraph;
    private String mArtistId;
    private eSentenceMode mSentenceMode = eSentenceMode.UNASSIGNED;
    private boolean mIsSelected = false;
    private Character mCharacter;
    @Exclude
    private String mFileName;
    private boolean mVocalizedInGroup;


    public Sentence(String key, String text, boolean isNewParagraph) {
        mKey = key;
        mText = text;
        mIsNewParagraph = isNewParagraph;
    }


    public eSentenceMode getMode() {
        return mSentenceMode;
    }

    public String getText() {
        return mText;
    }

    public String getId() {
        return mKey;
    }

    public String getKey() {
        return mKey;
    }

    public boolean isNewParagraph() {
        return mIsNewParagraph;
    }

    public boolean isSelected() {
        return mIsSelected;
    }

    public void setSelected(boolean isSelected) {
        mIsSelected = isSelected;
    }

    public void assignCharacter(@NonNull Character character) {
        mCharacter = character;
        mSentenceMode = eSentenceMode.ASSIGNED;
    }

    @NonNull
    public Character getCharacter() {
        return mCharacter;
    }


    @NonNull @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append(Sentence.class.getSimpleName());
        stringBuilder.append(" { ");

        stringBuilder.append("text: ");
        stringBuilder.append(mText);

        stringBuilder.append(", isNewParagraph: ");
        stringBuilder.append(mIsNewParagraph);

        stringBuilder.append(", artistId: ");
        stringBuilder.append(mArtistId);

        stringBuilder.append(", sentenceMode: ");
        stringBuilder.append(mSentenceMode);

        stringBuilder.append(", isSelected: ");
        stringBuilder.append(mIsSelected);

        /*stringBuilder.append(", : ");
        stringBuilder.append();*/

        stringBuilder.append(", key: ");
        stringBuilder.append(mKey);

        stringBuilder.append(" }");

        return stringBuilder.toString();
    }

    public void setRecordedFileName(String recordedFileName) {
        mSentenceMode = eSentenceMode.VOCALIZED;
        mFileName = recordedFileName;
    }

    public String getFileName() {
        return mFileName;
    }

    public void setVocalizedInGroup(boolean b) {
        mVocalizedInGroup = b;
    }
}
