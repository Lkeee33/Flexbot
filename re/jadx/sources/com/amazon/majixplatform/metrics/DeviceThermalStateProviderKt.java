package com.amazon.majixplatform.metrics;

import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceThermalStateProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toThermalStateMetricValue", "", "", "MajixAndroidPlatform_ProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DeviceThermalStateProviderKt {
    public static final String toThermalStateMetricValue(int i2) {
        switch (i2) {
            case 0:
                return "nominal";
            case 1:
            case 2:
                return "fair";
            case 3:
                return "serious";
            case 4:
            case 5:
            case 6:
                return "critical";
            default:
                return "unknown";
        }
    }
}
