package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.spans;

import androidx.core.graphics.ColorUtils;

public class SpanColorHelper {

    private static final float DEFAULT_LIGHTNESS = 1f;

    public static int makeColor(int basicColor, float saturation) {

        float[] HSLComponents = new float[3];

        ColorUtils.colorToHSL(basicColor, HSLComponents);

        return ColorUtils.HSLToColor(new float[] {
                90,
                0.5f,
                0,5f
        });
    }
}
