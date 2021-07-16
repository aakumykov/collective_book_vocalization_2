package com.gitlab.aakumykov.collective_book_vocalization_2.sentence;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.eSentenceMode;
import com.google.firebase.firestore.Exclude;

import org.jetbrains.annotations.NotNull;

@Entity( tableName = "sentences" )
public class SentencePOJO {

    @NonNull @PrimaryKey
    private String id;

    private int orderNum;

    @NonNull
    private String bookId;

    @Nullable
    private String heroId;

    @Nullable
    private String recordId;

    @Nullable
    private String groupId;

    @NonNull
    private String text;

    @NonNull
    private eSentenceMode sentenceMode = eSentenceMode.UNASSIGNED;

    @Ignore
    private boolean isSelected = false;

    @Exclude @Nullable
    private String fileName;

    private boolean isNewParagraph;


    public SentencePOJO() {
    }

    public SentencePOJO (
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

    public void setId(@NonNull String id) {
        this.id = id;
    }

    public void setBookId(@NonNull String bookId) {
        this.bookId = bookId;
    }

    public void setText(@NonNull String text) {
        this.text = text;
    }

    public void setNewParagraph(boolean newParagraph) {
        isNewParagraph = newParagraph;
    }

    @NonNull
    public eSentenceMode getSentenceMode() {
        return sentenceMode;
    }

    public void setSentenceMode(@NonNull eSentenceMode sentenceMode) {
        this.sentenceMode = sentenceMode;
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

    public String getFileName() {
        return fileName;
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
