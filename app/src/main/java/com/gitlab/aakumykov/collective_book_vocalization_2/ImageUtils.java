package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.content.Context;
import android.graphics.drawable.Drawable;

import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.core.graphics.drawable.DrawableCompat;

public class ImageUtils {

    public static void setDrawableColor(@NonNull Context context, Drawable drawable, @ColorRes int colorId) {
        Drawable wrappedDrawable = DrawableCompat.wrap(drawable);
        DrawableCompat.setTint(wrappedDrawable, context.getResources().getColor(colorId));
    }

}
