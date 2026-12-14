package com.amazon.majixplatform.metrics;

import android.content.Context;
import android.os.PowerManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceThermalStateProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/majixplatform/metrics/DeviceThermalStateProvider;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "powerManager", "Landroid/os/PowerManager;", "getThermalState", "", "Companion", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeviceThermalStateProvider {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String UNKNOWN = "unknown";
    private final PowerManager powerManager;

    /* JADX INFO: compiled from: DeviceThermalStateProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/majixplatform/metrics/DeviceThermalStateProvider$Companion;", "", "<init>", "()V", "UNKNOWN", "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DeviceThermalStateProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getApplicationContext().getSystemService("power");
        this.powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
    }

    public final String getThermalState() {
        String thermalStateMetricValue;
        PowerManager powerManager = this.powerManager;
        return (powerManager == null || (thermalStateMetricValue = DeviceThermalStateProviderKt.toThermalStateMetricValue(powerManager.getCurrentThermalStatus())) == null) ? "unknown" : thermalStateMetricValue;
    }
}
