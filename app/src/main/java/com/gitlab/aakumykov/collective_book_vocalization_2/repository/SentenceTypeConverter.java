package com.gitlab.aakumykov.collective_book_vocalization_2.repository;

import androidx.room.TypeConverter;

public class SentenceTypeConverter {

    @TypeConverter
    public String fromNewParagraphToString(iBooksRepository isNewParagraph) {
        return String.valueOf(isNewParagraph);
    }


}
