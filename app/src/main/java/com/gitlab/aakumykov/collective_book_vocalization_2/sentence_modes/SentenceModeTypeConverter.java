package com.gitlab.aakumykov.collective_book_vocalization_2.sentence_modes;

import androidx.annotation.NonNull;
import androidx.room.TypeConverter;

public class SentenceModeTypeConverter {

    @TypeConverter
    public String fromSentenceMode(@NonNull SentenceMode sentenceMode) {
        return sentenceMode.getName();
    }

    @TypeConverter
    public SentenceMode toSentenceMode(@NonNull String modeName) {

        if (UnassignedSentenceMode.NAME.equals(modeName)) {
            return new UnassignedSentenceMode();
        }
        else if (AssignedSentenceMode.NAME.equals(modeName)) {
            return new AssignedSentenceMode();
        }
        else if (VocalizedSentenceMode.NAME.equals(modeName)) {
            return new VocalizedSentenceMode();
        }
        else if (SavedSentenceMode.NAME.equals(modeName)) {
            return new SavedSentenceMode();
        }
        else {
            throw new IllegalArgumentException("Unsupported modeName: "+modeName);
        }
    }
}
