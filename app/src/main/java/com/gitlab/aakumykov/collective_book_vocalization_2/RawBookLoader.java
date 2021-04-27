package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class RawBookLoader {

    private static final String TAG = RawBookLoader.class.getSimpleName();

    public static List<Sentence> readBookFromResource(Context context, int rawTextResourceId) {

        // Загружаю книгу построчно, т.е. в виде параграфов
        final String dialogPattern = "^\\s*[-]+\\s*.+$";
        final String firstLineIndent = "  ";

        List<String> paragraphList = new ArrayList<>();

        InputStream inputStream = context.getResources().openRawResource(rawTextResourceId);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

        String oneLine;
        try {
            oneLine = bufferedReader.readLine();
            while (null != oneLine) {

                if (!TextUtils.isEmpty(oneLine)) {
                    // Добавляю красную строку
                    if (!oneLine.matches(dialogPattern))
                        oneLine = firstLineIndent + oneLine;

                    paragraphList.add(oneLine);
                }

                oneLine = bufferedReader.readLine();
            }
        }
        catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        try {
            bufferedReader.close();
            inputStream.close();
        }
        catch (IOException e) {
            Log.e(TAG, e.getMessage(), e);
        }


        // Разбиваю параграфы на строки
        List<Sentence> sentenceList = new ArrayList<>();

        for (String par : paragraphList) {
            String[] sentenceStrings = par.split("[.]\\s+");

            for (int i=0; i<sentenceStrings.length; i++) {
                String oneSentenceString = sentenceStrings[i];
                oneSentenceString += ". ";

                Sentence sentence = new Sentence(
                        UUID.randomUUID().toString(),
                        oneSentenceString,
                        0 == i
                );

                sentenceList.add(sentence);
            }
        }

        return sentenceList;
    }

}
