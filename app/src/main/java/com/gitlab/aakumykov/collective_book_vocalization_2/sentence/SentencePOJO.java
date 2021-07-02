package com.gitlab.aakumykov.collective_book_vocalization_2.sentence;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.gitlab.aakumykov.collective_book_vocalization_2.eSentenceMode;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence_modes.SentenceMode;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence_modes.SentenceModeTypeConverter;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence_modes.UnassignedSentenceMode;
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
    private String heroId;

    @Nullable
    private String recordId;

    @Nullable
    private String groupId;

    @NonNull
    private final String text;

    @NonNull
    private eSentenceMode sentenceMode = eSentenceMode.UNASSIGNED;

    @NonNull
    @TypeConverters( SentenceModeTypeConverter.class )
    private SentenceMode newSentenceMode = new UnassignedSentenceMode();

    @Ignore
    private boolean isSelected = false;

    @Exclude @Nullable
    private String fileName;

    private final boolean isNewParagraph;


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


    @NonNull
    public SentenceMode getNewSentenceMode() {
        return newSentenceMode;
    }

    public void setNewSentenceMode(@NonNull SentenceMode newSentenceMode) {
        this.newSentenceMode = newSentenceMode;
    }
}
