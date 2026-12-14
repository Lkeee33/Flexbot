package com.amazon.rabbit.android.guidance.showitineraryoverview;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.taskhandlers.itineraryoverview.createitineraryoverview.RouteFirstFeatureGate;
import com.amazon.rabbit.android.taskhandlers.itineraryoverview.model.GuidanceRouteFirstType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteFirstFeatureGateImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/guidance/showitineraryoverview/RouteFirstFeatureGateImpl;", "Lcom/amazon/rabbit/android/taskhandlers/itineraryoverview/createitineraryoverview/RouteFirstFeatureGate;", "<init>", "()V", "isFeatureEnabled", "", "routeFirstType", "Lcom/amazon/rabbit/android/taskhandlers/itineraryoverview/model/GuidanceRouteFirstType;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RouteFirstFeatureGateImpl implements RouteFirstFeatureGate {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: RouteFirstFeatureGateImpl.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GuidanceRouteFirstType.values().length];
            try {
                iArr[GuidanceRouteFirstType.UNPACKED_DELIVERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GuidanceRouteFirstType.GROUPED_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GuidanceRouteFirstType.GROUPED_STOP_WITH_X_LOCATIONS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public RouteFirstFeatureGateImpl() {
    }

    @Override // com.amazon.rabbit.android.taskhandlers.itineraryoverview.createitineraryoverview.RouteFirstFeatureGate
    public boolean isFeatureEnabled(GuidanceRouteFirstType routeFirstType) {
        Intrinsics.checkNotNullParameter(routeFirstType, "routeFirstType");
        int i2 = WhenMappings.$EnumSwitchMapping$0[routeFirstType.ordinal()];
        if (i2 != 1) {
            return i2 != 2 && i2 == 3;
        }
        return true;
    }
}
