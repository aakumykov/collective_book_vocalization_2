package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.List;

public class RawTextProcessor {

    public static List<String> splitTextToLines(@NonNull String rawText) {

        List<String> lines = new ArrayList<>();

        for (String oneLine : rawText.split(Config.EOL_PATTERN))
            lines.add(oneLine.trim());

        return lines;
    }
}
