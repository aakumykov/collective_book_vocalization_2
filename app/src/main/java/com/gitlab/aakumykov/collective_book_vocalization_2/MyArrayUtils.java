package com.gitlab.aakumykov.collective_book_vocalization_2;

import java.util.List;

import javax.annotation.Nullable;

public class MyArrayUtils {

    @Nullable
    public static String join(String glue, List<String> inputList) {

        if (0 == inputList.size())
            return null;

        if (1 == inputList.size())
            return inputList.get(0);

        StringBuilder stringBuilder = new StringBuilder();
        for (int i=0; i<inputList.size()-1; i++) {
            stringBuilder.append(inputList.get(i));
            stringBuilder.append(glue);
        }

        return stringBuilder.toString() + inputList.get(inputList.size()-1);
    }
}
