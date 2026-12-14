package com.amazon.rabbit.android.presentation.itinerary.injection;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.RLog;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegacyRouteInjectionAlertGate.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jd\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u001a\u0010\u000f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b0\fH\u0007R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/injection/LegacyRouteInjectionAlertGate;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "resolveTimeWindow", "Lkotlin/Pair;", "slideRuleEnabled", "", "hasCurrentStop", "Lkotlin/Function0;", "hasPendingStops", "isRouteInjectionPlanned", "windowProvider", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LegacyRouteInjectionAlertGate {
    public static final int $stable = 0;
    public static final LegacyRouteInjectionAlertGate INSTANCE = new LegacyRouteInjectionAlertGate();
    private static final String TAG = "LegacyRouteInjectionAlertGate";

    private LegacyRouteInjectionAlertGate() {
    }

    @JvmStatic
    public static final Pair<String, String> resolveTimeWindow(boolean slideRuleEnabled, Function0<Boolean> hasCurrentStop, Function0<Boolean> hasPendingStops, Function0<Boolean> isRouteInjectionPlanned, Function0<Pair<String, String>> windowProvider) {
        Intrinsics.checkNotNullParameter(hasCurrentStop, "hasCurrentStop");
        Intrinsics.checkNotNullParameter(hasPendingStops, "hasPendingStops");
        Intrinsics.checkNotNullParameter(isRouteInjectionPlanned, "isRouteInjectionPlanned");
        Intrinsics.checkNotNullParameter(windowProvider, "windowProvider");
        if (slideRuleEnabled) {
            return null;
        }
        try {
            if (hasCurrentStop.invoke().booleanValue() || hasPendingStops.invoke().booleanValue() || !isRouteInjectionPlanned.invoke().booleanValue()) {
                return null;
            }
            return windowProvider.invoke();
        } catch (Exception e2) {
            RLog.e(TAG, "resolveTimeWindow failed → suppressing legacy alert", e2);
            return null;
        }
    }
}
