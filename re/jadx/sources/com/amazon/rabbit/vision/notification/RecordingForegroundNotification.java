package com.amazon.rabbit.vision.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.amazon.rabbit.android.vision.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecordingForegroundNotification.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/vision/notification/RecordingForegroundNotification;", "", "<init>", "()V", "createNotification", "Landroid/app/Notification;", "context", "Landroid/content/Context;", "createNotificationChannel", "", "resumeRabbitPendingIntent", "Landroid/app/PendingIntent;", "RabbitAndroidVision_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RecordingForegroundNotification {
    private final PendingIntent resumeRabbitPendingIntent(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(805306368);
        } else {
            launchIntentForPackage = null;
        }
        PendingIntent activity = PendingIntent.getActivity(context, 0, launchIntentForPackage, 67108864);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }

    public final Notification createNotification(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Notification notificationBuild = new NotificationCompat.Builder(context, "screen_foreground_channel").setContentTitle(context.getString(R.string.screen_recording_notification_title)).setContentText(context.getString(R.string.screen_recording_notification_text)).setSmallIcon(R.drawable.ic_recording_notification).setContentIntent(resumeRabbitPendingIntent(context)).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    public final void createNotificationChannel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NotificationChannel notificationChannel = new NotificationChannel("screen_foreground_channel", context.getString(R.string.screen_recording_channel_name), 3);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
    }
}
