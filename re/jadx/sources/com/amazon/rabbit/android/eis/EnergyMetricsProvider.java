package com.amazon.rabbit.android.eis;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.OutcomeReceiver;
import android.os.PowerMonitor;
import android.os.PowerMonitorReadings;
import android.os.health.SystemHealthManager;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnergyMetricsProvider.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0011\u001a\u00020\u0012H\u0007J0\u0010\u0013\u001a\u00020\u00142&\u0010\u0015\u001a\"\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0017j\u0004\u0018\u0001`\u001a\u0012\u0004\u0012\u00020\u00140\u0016H\u0007J\u0016\u0010\u000b\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u001bH\u0007J0\u0010\u001c\u001a\u00020\u00142&\u0010\u0015\u001a\"\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0017j\u0004\u0018\u0001`\u001a\u0012\u0004\u0012\u00020\u00140\u0016H\u0003R,\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/eis/EnergyMetricsProvider;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "supportedPowerMonitors", "", "Landroid/os/PowerMonitor;", "getSupportedPowerMonitors$annotations", "()V", "getSupportedPowerMonitors", "()Ljava/util/List;", "setSupportedPowerMonitors", "(Ljava/util/List;)V", "systemHealthManager", "Landroid/os/health/SystemHealthManager;", "isAtLeastAndroid15", "", "fetchPowerMonitorReadings", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lkotlin/Function1;", "", "", "", "Lcom/amazon/rabbit/android/eis/EnergyMetric;", "Lkotlin/Function0;", "fetchReadings", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EnergyMetricsProvider {
    public static final int $stable = 8;
    private List<PowerMonitor> supportedPowerMonitors;
    private final SystemHealthManager systemHealthManager;

    @Inject
    public EnergyMetricsProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("systemhealth");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.health.SystemHealthManager");
        this.systemHealthManager = (SystemHealthManager) systemService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchPowerMonitorReadings$lambda$0(EnergyMetricsProvider energyMetricsProvider, Function1 function1) {
        energyMetricsProvider.fetchReadings(new EnergyMetricsProvider$$ExternalSyntheticLambda3(function1, 0));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchPowerMonitorReadings$lambda$0$0(Function1 function1, Map map) {
        function1.invoke(map);
        return Unit.INSTANCE;
    }

    @SuppressLint({"NewApi"})
    private final void fetchReadings(final Function1<? super Map<String, Long>, Unit> callback) {
        final List<PowerMonitor> list = this.supportedPowerMonitors;
        if (list != null) {
            this.systemHealthManager.getPowerMonitorReadings(list, null, new OutcomeReceiver() { // from class: com.amazon.rabbit.android.eis.EnergyMetricsProvider$$ExternalSyntheticLambda2
                @Override // android.os.OutcomeReceiver
                public final void onResult(Object obj) {
                    EnergyMetricsProvider.fetchReadings$lambda$0$0(list, callback, (PowerMonitorReadings) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchReadings$lambda$0$0(List list, Function1 function1, PowerMonitorReadings powerMonitorReadings) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PowerMonitor powerMonitor = (PowerMonitor) it.next();
            linkedHashMap.put(powerMonitor.getName(), Long.valueOf(powerMonitorReadings.getConsumedEnergy(powerMonitor)));
        }
        function1.invoke(linkedHashMap);
    }

    @VisibleForTesting
    public static /* synthetic */ void getSupportedPowerMonitors$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSupportedPowerMonitors$lambda$0(EnergyMetricsProvider energyMetricsProvider, Function0 function0, List list) {
        energyMetricsProvider.supportedPowerMonitors = list;
        function0.invoke();
    }

    @SuppressLint({"NewApi"})
    public final void fetchPowerMonitorReadings(Function1<? super Map<String, Long>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isAtLeastAndroid15()) {
            getSupportedPowerMonitors(new EnergyMetricsProvider$$ExternalSyntheticLambda4(0, this, callback));
        } else {
            callback.invoke(null);
        }
    }

    public final List<PowerMonitor> getSupportedPowerMonitors() {
        return this.supportedPowerMonitors;
    }

    @SuppressLint({"NewApi"})
    @VisibleForTesting
    public final void getSupportedPowerMonitors(final Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.supportedPowerMonitors == null) {
            this.systemHealthManager.getSupportedPowerMonitors(null, new Consumer() { // from class: com.amazon.rabbit.android.eis.EnergyMetricsProvider$$ExternalSyntheticLambda1
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    EnergyMetricsProvider.getSupportedPowerMonitors$lambda$0(this.f$0, callback, (List) obj);
                }
            });
        } else {
            callback.invoke();
        }
    }

    @VisibleForTesting
    public final boolean isAtLeastAndroid15() {
        return Build.VERSION.SDK_INT >= 35;
    }

    public final void setSupportedPowerMonitors(List<PowerMonitor> list) {
        this.supportedPowerMonitors = list;
    }
}
