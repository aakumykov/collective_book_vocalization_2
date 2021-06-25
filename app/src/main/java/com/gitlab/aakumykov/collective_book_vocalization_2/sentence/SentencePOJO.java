package com.gitlab.aakumykov.collective_book_vocalization_2.sentence;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import com.gitlab.aakumykov.collective_book_vocalization_2.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.eSentenceMode;
import com.google.firebase.firestore.Exclude;

import org.jetbrains.annotations.NotNull;

@Entity( tableName = "sentences" )
public class SentencePOJO {

    @NonNull @PrimaryKey
    private final String id;

    private int orderNum;

    @NonNull
    private final String bookId;

    @Nullable
    private String recordId;

    @Nullable
    private String groupId;

    @NonNull
    private final String text;

    @NonNull
    private eSentenceMode sentenceMode = eSentenceMode.UNASSIGNED;

    @Nullable
    private String heroId;

    @Ignore
    private boolean isSelected = false;

    @Ignore @Nullable
    private Hero mHero;

    @Exclude @Nullable
    private String fileName;

    private final boolean isNewParagraph;

    private boolean vocalizedInGroup = false;


    public SentencePOJO(
            @NotNull String id,
            @NotNull String bookId,
            @NotNull String text,
            boolean isNewParagraph
    ) {
        this.id = id;
        this.bookId = bookId;
        this.text = text;
        this.isNewParagraph = isNewParagraph;
    }


    public eSentenceMode getMode() {
        return sentenceMode;
    }

    public String getText() {
        return text;
    }

    public String getId() {
        return id;
    }

    @NonNull
    public eSentenceMode getSentenceMode() {
        return sentenceMode;
    }

    public void setSentenceMode(@NonNull eSentenceMode sentenceMode) {
        this.sentenceMode = sentenceMode;
    }

    public boolean isVocalizedInGroup() {
        return vocalizedInGroup;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    @NonNull
    public String getBookId() {
        return bookId;
    }

    public boolean isNewParagraph() {
        return isNewParagraph;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean isSelected) {
        this.isSelected = isSelected;
    }


    /*public void toggleSelection() {
        this.isSelected = !this.isSelected;
    }*/

    public void assignHero(@NonNull Hero hero) {
        this.mHero = hero;
        this.heroId = hero.getId();
        sentenceMode = eSentenceMode.ASSIGNED;
    }

    @NonNull
    public Hero getCharacter() {
        return mHero;
    }


    @NonNull @Override
    public String toString() {

        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append(SentencePOJO.class.getSimpleName());
        stringBuilder.append(" { ");

        stringBuilder.append("order: ");
        stringBuilder.append(orderNum);

        stringBuilder.append(", isSelected: ");
        stringBuilder.append(isSelected);

        stringBuilder.append(", mHero: ");
        stringBuilder.append(null != mHero ? getCharacter().getName() : "");

        stringBuilder.append(", text: ");
        stringBuilder.append(text);

        stringBuilder.append(", isNewParagraph: ");
        stringBuilder.append(isNewParagraph);

        stringBuilder.append(", sentenceMode: ");
        stringBuilder.append(sentenceMode);

        /*stringBuilder.append(", : ");
        stringBuilder.append();*/

        stringBuilder.append(", key: ");
        stringBuilder.append(id);

        stringBuilder.append(" }");

        return stringBuilder.toString();
    }

    public void setRecordedFileName(String recordedFileName) {

        /*sentenceMode = eSentenceMode.VOCALIZED;
        fileName = recordedFileName;*/
    }

    public String getFileName() {
        return fileName;
    }

    public void setVocalizedInGroup(boolean b) {
        vocalizedInGroup = b;
    }


    public void setRecordId(@NonNull String recordId) {
        this.recordId = recordId;
    }

    @Nullable
    public String getRecordId() {
        return recordId;
    }


    public void setGroupId(@Nullable String groupId) {
        this.groupId = groupId;
    }

    @Nullable
    public String getGroupId() {
        return groupId;
    }


    public void setOrderNum(int orderNum) {
        this.orderNum = orderNum;
    }

    public int getOrderNum() {
        return orderNum;
    }


    @Nullable
    public String getHeroId() {
        return heroId;
    }

    public void setHeroId(@Nullable String heroId) {
        this.heroId = heroId;
    }
}
