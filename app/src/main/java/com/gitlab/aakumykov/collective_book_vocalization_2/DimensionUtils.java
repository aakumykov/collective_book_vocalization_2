package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.content.Context;
import android.util.DisplayMetrics;

import androidx.annotation.NonNull;

public class DimensionUtils {

    public static float getSizeForScreen(@NonNull Context context,
                                       @NonNull int dimensionResourceId) {

        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();

        float rawDimenValue = context.getResources().getDimension(dimensionResourceId);

        return rawDimenValue / displayMetrics.density;
    }
}
