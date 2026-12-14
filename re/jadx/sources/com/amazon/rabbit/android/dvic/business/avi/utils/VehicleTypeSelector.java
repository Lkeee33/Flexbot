package com.amazon.rabbit.android.dvic.business.avi.utils;

import androidx.annotation.DrawableRes;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.R;
import com.amazon.rabbit.android.dvic.models.VehicleType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleTypeSelector.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/avi/utils/VehicleTypeSelector;", "", "<init>", "()V", "getVehicleDrawable", "", "vehicleType", "Lcom/amazon/rabbit/android/dvic/models/VehicleType;", "stateAVI", "Lcom/amazon/rabbit/android/dvic/business/avi/utils/ScanStateAVI;", "getScanCompleteDrawable", "getScanFailedDrawable", "getScanDriveDrawable", "getParkFirstVehicleDrawable", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleTypeSelector {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: VehicleTypeSelector.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ScanStateAVI.values().length];
            try {
                iArr[ScanStateAVI.SCAN_COMPLETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScanStateAVI.SCAN_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScanStateAVI.SCAN_DRIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ScanStateAVI.PARK_FIRST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VehicleType.values().length];
            try {
                iArr2[VehicleType.STEP_VAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[VehicleType.BOX_TRUCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[VehicleType.VAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[VehicleType.THREE_WHEELER.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[VehicleType.TWO_WHEELER.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[VehicleType.E_BIKE.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[VehicleType.E_CARGO_BIKE.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private final int getParkFirstVehicleDrawable(VehicleType vehicleType) {
        switch (WhenMappings.$EnumSwitchMapping$1[vehicleType.ordinal()]) {
            case 1:
                return R.drawable.ic_avi_stepvan;
            case 2:
                return R.drawable.ic_avi_sprinter;
            case 3:
                return R.drawable.ic_avi_inspection_parking;
            case 4:
                return R.drawable.ic_avi_three_wheeler;
            case 5:
                return R.drawable.ic_avi_two_wheeler;
            case 6:
                return R.drawable.ic_avi_ebike;
            case 7:
                return R.drawable.ic_avi_ecargobike;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final int getScanCompleteDrawable(VehicleType vehicleType) {
        switch (WhenMappings.$EnumSwitchMapping$1[vehicleType.ordinal()]) {
            case 1:
                return R.drawable.ic_avi_stepvan_success;
            case 2:
                return R.drawable.ic_avi_sprinter_success;
            case 3:
                return R.drawable.ic_avi_sprinter_success;
            case 4:
                return R.drawable.ic_avi_three_wheeler_success;
            case 5:
                return R.drawable.ic_avi_two_wheeler_success;
            case 6:
                return R.drawable.ic_avi_ebike_success;
            case 7:
                return R.drawable.ic_avi_ecargobike_success;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final int getScanDriveDrawable(VehicleType vehicleType) {
        switch (WhenMappings.$EnumSwitchMapping$1[vehicleType.ordinal()]) {
            case 1:
                return R.drawable.ic_avi_stepvan;
            case 2:
                return R.drawable.ic_avi_sprinter;
            case 3:
                return R.drawable.ic_avi_sprinter;
            case 4:
                return R.drawable.ic_avi_three_wheeler;
            case 5:
                return R.drawable.ic_avi_two_wheeler;
            case 6:
                return R.drawable.ic_avi_ebike;
            case 7:
                return R.drawable.ic_avi_ecargobike;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final int getScanFailedDrawable(VehicleType vehicleType) {
        switch (WhenMappings.$EnumSwitchMapping$1[vehicleType.ordinal()]) {
            case 1:
                return R.drawable.ic_avi_stepvan_fail;
            case 2:
                return R.drawable.ic_avi_sprinter_fail;
            case 3:
                return R.drawable.ic_avi_inspection_tunnel;
            case 4:
                return R.drawable.ic_avi_three_wheeler_fail;
            case 5:
                return R.drawable.ic_avi_two_wheeler_fail;
            case 6:
                return R.drawable.ic_avi_ebike_fail;
            case 7:
                return R.drawable.ic_avi_ecargobike_fail;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @DrawableRes
    public final int getVehicleDrawable(VehicleType vehicleType, ScanStateAVI stateAVI) {
        Intrinsics.checkNotNullParameter(vehicleType, "vehicleType");
        Intrinsics.checkNotNullParameter(stateAVI, "stateAVI");
        int i2 = WhenMappings.$EnumSwitchMapping$0[stateAVI.ordinal()];
        if (i2 == 1) {
            return getScanCompleteDrawable(vehicleType);
        }
        if (i2 == 2) {
            return getScanFailedDrawable(vehicleType);
        }
        if (i2 == 3) {
            return getScanDriveDrawable(vehicleType);
        }
        if (i2 == 4) {
            return getParkFirstVehicleDrawable(vehicleType);
        }
        throw new NoWhenBranchMatchedException();
    }
}
