package com.amazon.rabbit.android.business.localrushretail;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalRushRetailLocalNotificationManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/business/localrushretail/LocalRushRetailNextDayNotificationPublisher;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "eventClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "getEventClient", "()Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "setEventClient", "(Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocalRushRetailNextDayNotificationPublisher extends BroadcastReceiver {
    public static final int $stable = 8;

    @Inject
    public IRabbitEventClient eventClient;

    public LocalRushRetailNextDayNotificationPublisher() {
        DaggerAndroid.inject(this);
    }

    public final IRabbitEventClient getEventClient() {
        IRabbitEventClient iRabbitEventClient = this.eventClient;
        if (iRabbitEventClient != null) {
            return iRabbitEventClient;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventClient");
        return null;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (Intrinsics.areEqual("android.intent.action.BOOT_COMPLETED", intent.getAction())) {
            RLog.i("LocalRushRetailNextDayNotificationPublisher", "Device rebooted, unable to show next day reminder notification", (Throwable) null);
            return;
        }
        LocalRushRetailHelper.INSTANCE.recordReminderShown(getEventClient());
        Notification notification = (Notification) intent.getParcelableExtra("LOCAL_RUSH_RETAIL_NEXT_DAY_REMINDER_NOTIFICATION");
        if (notification != null) {
            notificationManager.notify(111, notification);
        }
    }

    public final void setEventClient(IRabbitEventClient iRabbitEventClient) {
        Intrinsics.checkNotNullParameter(iRabbitEventClient, "<set-?>");
        this.eventClient = iRabbitEventClient;
    }
}
