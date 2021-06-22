package com.gitlab.aakumykov.helpers_module;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;

import static android.content.Context.NOTIFICATION_SERVICE;

public class NotificationHelper {

    public static void createNotificationChannel(
            @NonNull Context context,
            @NonNull String channelId,
            int channelName
    ) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationManager notificationManager =
                    (NotificationManager) context.getSystemService(NOTIFICATION_SERVICE);

            notificationManager.createNotificationChannel(new NotificationChannel(
                    channelId,
                    context.getString(channelName),
                    NotificationManager.IMPORTANCE_DEFAULT
            ));
        }
    }

    public static Notification createOngoingNotification(
            @NonNull Context context,
            @NonNull String channelId,
            int titleStringResourceId,
            int textStringResourceId,
            int smallIconDrawableResourceId
    ) {
        return new NotificationCompat.Builder(
                context,
                channelId
        )
                .setSmallIcon(smallIconDrawableResourceId)
                .setContentTitle(context.getString(titleStringResourceId))
                .setContentText(context.getString(textStringResourceId))
                .build();
    }
}
