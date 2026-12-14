package com.amazon.rabbit.android.presentation.instantoffers;

import com.amazon.omwbuseyservice.offers.LocationType;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes9.dex */
public class StopTypeUtils {

    /* JADX INFO: renamed from: com.amazon.rabbit.android.presentation.instantoffers.StopTypeUtils$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$omwbuseyservice$offers$LocationType;
        static final /* synthetic */ int[] $SwitchMap$com$amazon$rabbit$android$presentation$instantoffers$StopType;

        static {
            int[] iArr = new int[LocationType.values().length];
            $SwitchMap$com$amazon$omwbuseyservice$offers$LocationType = iArr;
            try {
                iArr[LocationType.PICKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$omwbuseyservice$offers$LocationType[LocationType.DELIVERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$omwbuseyservice$offers$LocationType[LocationType.START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[StopType.values().length];
            $SwitchMap$com$amazon$rabbit$android$presentation$instantoffers$StopType = iArr2;
            try {
                iArr2[StopType.PICKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$presentation$instantoffers$StopType[StopType.DELIVERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static int getLocationTypeResourceID(LocationType locationType) {
        if (locationType == null) {
            throw new IllegalArgumentException("stop type value is null");
        }
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$omwbuseyservice$offers$LocationType[locationType.ordinal()];
        if (i2 == 1) {
            return R.string.io_detail_tr_info_pickup;
        }
        if (i2 == 2) {
            return R.string.io_detail_tr_info_deliver;
        }
        if (i2 == 3) {
            return R.string.io_detail_tr_info_start;
        }
        throw new IllegalArgumentException("Unknown stop type value: " + locationType);
    }

    public static StopType getStopTypeForItineraryStop(int i2) {
        return i2 == 1 ? StopType.PICKUP : StopType.DELIVERY;
    }

    public static int getStopTypeResourceID(StopType stopType) {
        if (stopType == null) {
            throw new IllegalArgumentException("stop type value is null");
        }
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$rabbit$android$presentation$instantoffers$StopType[stopType.ordinal()];
        if (i2 == 1) {
            return R.string.io_detail_tr_info_pickup;
        }
        if (i2 == 2) {
            return R.string.io_detail_tr_info_deliver;
        }
        throw new IllegalArgumentException("Unknown stop type value: " + stopType);
    }

    public static int getStopTypeResourceIDForStopNumber(int i2) {
        return getStopTypeResourceID(getStopTypeForItineraryStop(i2));
    }
}
