package com.amazon.rabbitkirchhoff.locationcadence;

import kotlin.Metadata;

/* JADX INFO: compiled from: BatteryStateProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitkirchhoff/locationcadence/BatteryStateProvider;", "", "batteryPercent", "", "()Ljava/lang/Integer;", "isCharging", "", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BatteryStateProvider {
    Integer batteryPercent();

    boolean isCharging();
}
