package com.gitlab.aakumykov.collective_book_vocalization_2.sentence;

import androidx.annotation.NonNull;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import com.gitlab.aakumykov.collective_book_vocalization_2.Character;
import com.gitlab.aakumykov.collective_book_vocalization_2.eSentenceMode;
import com.google.firebase.firestore.Exclude;

import org.jetbrains.annotations.NotNull;

/*@Entity(
        tableName = "sentences"
)*/
public class Sentence {

    @NonNull @PrimaryKey
    private final String id;

    @NonNull
    private final String bookId;

    @NonNull
    private final String text;

    @NonNull
    private eSentenceMode mSentenceMode = eSentenceMode.UNASSIGNED;

    @Ignore
    private boolean mIsSelected = false;

    @Ignore
    private Character mCharacter;

    @Exclude
    private String mFileName;

    private boolean isNewParagraph = false;
    private boolean vocalizedInGroup = false;


    public Sentence(@NotNull String id, @NotNull String bookId, @NotNull String text, boolean isNewParagraph) {
        this.id = id;
        this.bookId = bookId;
        this.text = text;
        this.isNewParagraph = isNewParagraph;
    }


    public eSentenceMode getMode() {
        return mSentenceMode;
    }

    public String getText() {
        return text;
    }

    public String getId() {
        return id;
    }

    public boolean isNewParagraph() {
        return isNewParagraph;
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
        stringBuilder.append(text);

        stringBuilder.append(", isNewParagraph: ");
        stringBuilder.append(isNewParagraph);

        stringBuilder.append(", sentenceMode: ");
        stringBuilder.append(mSentenceMode);

        stringBuilder.append(", isSelected: ");
        stringBuilder.append(mIsSelected);

        /*stringBuilder.append(", : ");
        stringBuilder.append();*/

        stringBuilder.append(", key: ");
        stringBuilder.append(id);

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
        vocalizedInGroup = b;
    }
}
