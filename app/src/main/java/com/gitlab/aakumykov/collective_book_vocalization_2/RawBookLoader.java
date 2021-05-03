package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.annotation.Nullable;

public class RawBookLoader {

    public static final String PARAGRAPH_DELIMITER = "@PARAGRAPH@";
    private static final String TAG = RawBookLoader.class.getSimpleName();

    @Nullable
    public static String readBookFromResource(Context context, int rawTextResourceId) {

        StringBuilder stringBuilder = new StringBuilder();

        InputStream inputStream = context.getResources().openRawResource(rawTextResourceId);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

        String oneLine;
        try {
            oneLine = bufferedReader.readLine();
            while (null != oneLine) {
                if (!TextUtils.isEmpty(oneLine)) {
                    stringBuilder.append(oneLine);
                    stringBuilder.append(PARAGRAPH_DELIMITER);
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

        return stringBuilder.toString();
    }

}
