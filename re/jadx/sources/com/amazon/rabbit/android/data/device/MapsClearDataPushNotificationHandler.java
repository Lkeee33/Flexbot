package com.amazon.rabbit.android.data.device;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.geo.routing.IMapsDataManager;
import com.amazon.rabbit.android.data.device.model.PushMessage;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.util.ApplicationUtils;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsClearDataPushNotificationHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0002J\b\u0010\u0011\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/data/device/MapsClearDataPushNotificationHandler;", "Lcom/amazon/rabbit/android/data/device/PushNotificationHandler;", "context", "Landroid/content/Context;", "mapsDataManager", "Lcom/amazon/geo/routing/IMapsDataManager;", "<init>", "(Landroid/content/Context;Lcom/amazon/geo/routing/IMapsDataManager;)V", "canHandle", "", "message", "Lcom/amazon/rabbit/android/data/device/model/PushMessage;", "handle", "", "metric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "restartApp", "clearMapsData", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@VisibleForTesting
@Singleton
public class MapsClearDataPushNotificationHandler implements PushNotificationHandler {
    public static final String MESSAGE_TYPE = "MAPS_CLEAR_DATA";
    private final Context context;
    private final IMapsDataManager mapsDataManager;
    public static final int $stable = 8;

    @Inject
    public MapsClearDataPushNotificationHandler(Context context, IMapsDataManager mapsDataManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mapsDataManager, "mapsDataManager");
        this.context = context;
        this.mapsDataManager = mapsDataManager;
    }

    private final void clearMapsData() {
        this.mapsDataManager.clearMapsData(this.context);
    }

    private final void restartApp() {
        ApplicationUtils.restart(this.context);
    }

    @Override // com.amazon.rabbit.android.data.device.PushNotificationHandler
    public boolean canHandle(PushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return Intrinsics.areEqual(message.getMessageType(), MESSAGE_TYPE);
    }

    @Override // com.amazon.rabbit.android.data.device.PushNotificationHandler
    public void handle(PushMessage message, RabbitMetric metric) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(metric, "metric");
        RLog.i("MapsClearDataPushNotificationHandler", "Received and handling MAPS_CLEAR_DATA notification", (Throwable) null);
        try {
            clearMapsData();
            restartApp();
        } catch (Exception e2) {
            RLog.w("MapsClearDataPushNotificationHandler", "Unable to clear maps data", e2);
        }
    }
}
