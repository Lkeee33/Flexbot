package com.amazon.rabbit.breaks.business;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import androidx.core.os.BuildCompat;
import com.amazon.rabbit.android.data.sync.broadcast.BroadcastIntentDefinitions;
import com.amazon.rabbit.android.presentation.alert.notification.RabbitNotification;
import com.amazon.rabbit.android.presentation.alert.notification.RabbitNotificationType;
import com.amazon.rabbit.android.presentation.core.Extras;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes26.dex */
public class BreaksNotificationScheduler {
    private final AlarmManager mAlarmManager;
    private final Context mContext;

    @Inject
    public BreaksNotificationScheduler(Context context, AlarmManager alarmManager) {
        this.mContext = context;
        this.mAlarmManager = alarmManager;
    }

    private PendingIntent getNonRepeatNotificationPendingIntent(RabbitNotificationType rabbitNotificationType, Intent intent) {
        int i2 = BuildCompat.isAtLeastS() ? 201326592 : 134217728;
        Intent intent2 = new Intent(BroadcastIntentDefinitions.INTENT_ACTION_NOTIFICATION);
        intent2.putExtra(Extras.NOTIFICATION_TYPE, rabbitNotificationType.ordinal());
        intent2.putExtra(Extras.NOTIFICATION_QUANTITY, -1);
        intent2.putExtra(Extras.NOTIFICATION_INTENT, intent);
        intent2.setPackage(this.mContext.getPackageName());
        return PendingIntent.getBroadcast(this.mContext, rabbitNotificationType.ordinal(), intent2, i2);
    }

    private PendingIntent getRepeatNotificationPendingIntent(RabbitNotificationType rabbitNotificationType) {
        return getRepeatNotificationPendingIntent(rabbitNotificationType, -1);
    }

    private PendingIntent getRepeatNotificationPendingIntent(RabbitNotificationType rabbitNotificationType, int i2) {
        int i3 = BuildCompat.isAtLeastS() ? 201326592 : 134217728;
        Intent intent = new Intent(BroadcastIntentDefinitions.INTENT_REPEAT_NOTIFICATION);
        intent.putExtra(Extras.NOTIFICATION_TYPE, rabbitNotificationType.ordinal());
        intent.putExtra(Extras.NOTIFICATION_QUANTITY, i2);
        intent.setPackage(this.mContext.getPackageName());
        return PendingIntent.getBroadcast(this.mContext, rabbitNotificationType.ordinal(), intent, i3);
    }

    public void cancelAlarmManager(PendingIntent pendingIntent) {
        this.mAlarmManager.cancel(pendingIntent);
    }

    public void scheduleNonRepeatingNotification(RabbitNotification rabbitNotification, Intent intent, int i2) {
        setAlarmManager(i2, getNonRepeatNotificationPendingIntent(rabbitNotification.getNotificationType(), intent));
    }

    public void scheduleNotification(RabbitNotification rabbitNotification, int i2) {
        setAlarmManager(i2, getRepeatNotificationPendingIntent(rabbitNotification.getNotificationType(), rabbitNotification.getNotificationQuantity()));
    }

    public void setAlarmManager(int i2, PendingIntent pendingIntent) {
        this.mAlarmManager.setExact(2, SystemClock.elapsedRealtime() + ((long) i2), pendingIntent);
    }

    public void unscheduleNotification(RabbitNotificationType rabbitNotificationType) {
        cancelAlarmManager(getRepeatNotificationPendingIntent(rabbitNotificationType));
    }
}
