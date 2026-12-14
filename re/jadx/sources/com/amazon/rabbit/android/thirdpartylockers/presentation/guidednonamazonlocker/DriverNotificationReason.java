package com.amazon.rabbit.android.thirdpartylockers.presentation.guidednonamazonlocker;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;

/* JADX INFO: compiled from: HesFailureRoutingPolicy.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/DriverNotificationReason;", "", "<init>", "()V", "VALIDATE", "", "SLOT", "LOCKER_UNAVAILABLE", "CUSTOMER_PICKED_UP", "WHOLE_STOP", "", "getWHOLE_STOP", "()Ljava/util/Set;", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DriverNotificationReason {
    public static final String CUSTOMER_PICKED_UP = "CUSTOMER_PICKED_UP";
    public static final String LOCKER_UNAVAILABLE = "LOCKER_UNAVAILABLE";
    public static final String SLOT = "SLOT_ACCESS_FAILED";
    public static final DriverNotificationReason INSTANCE = new DriverNotificationReason();
    public static final String VALIDATE = "VALIDATE_FAILED";
    private static final Set<String> WHOLE_STOP = SetsKt__SetsKt.setOf((Object[]) new String[]{VALIDATE, "LOCKER_UNAVAILABLE"});

    private DriverNotificationReason() {
    }

    public final Set<String> getWHOLE_STOP() {
        return WHOLE_STOP;
    }
}
