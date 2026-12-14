package com.amazon.rabbit.android.accessinformation.distance;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.keygatewayservice.constants.AccessPointType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DistanceThresholdsProvider.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/distance/DistanceThresholdsProvider;", "", "<init>", "()V", "getThresholds", "Lcom/amazon/rabbit/android/accessinformation/distance/DistanceThresholds;", "accessPointType", "Lcom/amazon/keygatewayservice/constants/AccessPointType;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DistanceThresholdsProvider {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DistanceThresholdsProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AccessPointType.values().length];
            try {
                iArr[AccessPointType.CITIBOX_ACCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public DistanceThresholdsProvider() {
    }

    public final DistanceThresholds getThresholds(AccessPointType accessPointType) {
        Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
        return WhenMappings.$EnumSwitchMapping$0[accessPointType.ordinal()] == 1 ? new DistanceThresholds(10, 20) : new DistanceThresholds(25, 50);
    }
}
