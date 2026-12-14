package com.amazon.rabbit.android.accessinformation.deviceprecheck;

import com.amazon.nebulasdk.gateways.model.DeviceStatus;
import com.amazon.nebulasdk.gateways.model.DeviceStatusActionSource;
import com.amazon.rabbit.android.accessinformation.api.model.AccessPointStatus;
import com.amazon.rabbit.android.accessinformation.api.model.AccessPointStatusActionSource;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PreCheckModelMappers.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"fromNebulaModel", "Lcom/amazon/rabbit/android/accessinformation/api/model/AccessPointStatus;", "Lcom/amazon/nebulasdk/gateways/model/DeviceStatus;", "toNebulaModel", "Lcom/amazon/nebulasdk/gateways/model/DeviceStatusActionSource;", "Lcom/amazon/rabbit/android/accessinformation/api/model/AccessPointStatusActionSource;", "RabbitAndroidAccessInformation_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PreCheckModelMappersKt {

    /* JADX INFO: compiled from: PreCheckModelMappers.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DeviceStatus.values().length];
            try {
                iArr[DeviceStatus.AVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceStatus.UNAVAILABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeviceStatus.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AccessPointStatusActionSource.values().length];
            try {
                iArr2[AccessPointStatusActionSource.UNLOCK_ACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AccessPointStatusActionSource.DRIVER_PARKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AccessPointStatusActionSource.GPS_OVERRIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AccessPointStatusActionSource.MANUAL_GROUPING.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final AccessPointStatus fromNebulaModel(DeviceStatus deviceStatus) {
        Intrinsics.checkNotNullParameter(deviceStatus, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[deviceStatus.ordinal()];
        if (i2 == 1) {
            return AccessPointStatus.AVAILABLE;
        }
        if (i2 == 2) {
            return AccessPointStatus.UNAVAILABLE;
        }
        if (i2 == 3) {
            return AccessPointStatus.UNKNOWN;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final DeviceStatusActionSource toNebulaModel(AccessPointStatusActionSource accessPointStatusActionSource) {
        Intrinsics.checkNotNullParameter(accessPointStatusActionSource, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$1[accessPointStatusActionSource.ordinal()];
        if (i2 == 1) {
            return DeviceStatusActionSource.UNLOCK_ACTION;
        }
        if (i2 == 2) {
            return DeviceStatusActionSource.DRIVER_PARKED;
        }
        if (i2 == 3) {
            return DeviceStatusActionSource.GPS_OVERRIDE;
        }
        if (i2 == 4) {
            return DeviceStatusActionSource.MANUAL_GROUPING;
        }
        throw new NoWhenBranchMatchedException();
    }
}
