package com.amazon.rabbit.android.metrics;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BatteryManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/metrics/BatteryManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getBatteryStats", "Lcom/amazon/rabbit/android/metrics/BatteryStats;", "intent", "Landroid/content/Intent;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BatteryManager {
    public static final int $stable = 8;
    private final Context context;

    @Inject
    public BatteryManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final BatteryStats getBatteryStats() {
        return getBatteryStats(null);
    }

    public final BatteryStats getBatteryStats(Intent intent) {
        if (intent == null || !Intrinsics.areEqual(intent.getAction(), "android.intent.action.BATTERY_CHANGED")) {
            intent = ContextCompat.registerReceiver(this.context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 4);
        }
        if (intent == null) {
            return new BatteryStats(-1, false, false, false, false);
        }
        int intExtra = intent.getIntExtra("plugged", 0);
        int intExtra2 = -1;
        int intExtra3 = intent.getIntExtra("status", -1);
        boolean z2 = intExtra3 == 2 || intExtra3 == 5;
        boolean z3 = intExtra == 2;
        boolean z4 = intExtra == 1;
        boolean z5 = intExtra == 4;
        try {
            intExtra2 = (intent.getIntExtra("level", -1) * 100) / intent.getIntExtra("scale", 100);
        } catch (Exception unused) {
        }
        return new BatteryStats(intExtra2, z2, z3, z4, z5);
    }
}
