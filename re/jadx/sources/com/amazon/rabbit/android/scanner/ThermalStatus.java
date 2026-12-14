package com.amazon.rabbit.android.scanner;

import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import com.amazon.rabbitkirchhoff.SensorDataCollectionManager;
import com.amazon.rabbitkirchhoff.consumers.rapidclassification.RAPIDClassification;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: DeviceStatusProvider.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/scanner/ThermalStatus;", "", "<init>", "(Ljava/lang/String;I)V", StandardDeliveryMetrics.NONE, RAPIDClassification.LIGHT_FLOW_NAME, "Moderate", "Severe", "Critical", "Emergency", SensorDataCollectionManager.SHUTDOWN, "Unknown", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ThermalStatus {
    None,
    Light,
    Moderate,
    Severe,
    Critical,
    Emergency,
    Shutdown,
    Unknown;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ThermalStatus> getEntries() {
        return $ENTRIES;
    }
}
