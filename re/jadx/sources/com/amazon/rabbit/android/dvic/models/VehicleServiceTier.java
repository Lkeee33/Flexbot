package com.amazon.rabbit.android.dvic.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: VehicleData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001c\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/dvic/models/VehicleServiceTier;", "", "<init>", "(Ljava/lang/String;I)V", "BOX_TRUCK_SMALL", "BOX_TRUCK_MEDIUM", "BOX_TRUCK_LARGE", "LARGE_CARGO_VAN", "MEDIUM_CARGO_VAN", "SMALL_CARGO_VAN", "LARGE_PASSENGER_VEHICLE", "STANDARD_CARGO_VAN", "XL_CARGO_VAN", "MEDIUM_LOW_EMISSIONS_CARGO_VAN", "LARGE_LOW_EMISSIONS_CARGO_VAN", "STEP_VAN", "STANDARD_PARCEL_MEDIUM_VAN", "ELECTRIC_STANDARD_CARGO_VAN", "SMALL_BOX_TRUCK", "THREE_WHEELER", "BIKE", "TWO_WHEELER", "REAR_CARGO_BIKE_LARGE", "CARGO_EBIKE_EXTRA_LARGE", "CARGO_EBIKE_LARGE", "CARGO_ELECTRIC_BICYCLE", "STANDARD_LTHREE_EV", "CARGO_ELECTRIC_BIKE", "CARGO_ELECTRIC_BICYCLE_SMALL", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum VehicleServiceTier {
    BOX_TRUCK_SMALL,
    BOX_TRUCK_MEDIUM,
    BOX_TRUCK_LARGE,
    LARGE_CARGO_VAN,
    MEDIUM_CARGO_VAN,
    SMALL_CARGO_VAN,
    LARGE_PASSENGER_VEHICLE,
    STANDARD_CARGO_VAN,
    XL_CARGO_VAN,
    MEDIUM_LOW_EMISSIONS_CARGO_VAN,
    LARGE_LOW_EMISSIONS_CARGO_VAN,
    STEP_VAN,
    STANDARD_PARCEL_MEDIUM_VAN,
    ELECTRIC_STANDARD_CARGO_VAN,
    SMALL_BOX_TRUCK,
    THREE_WHEELER,
    BIKE,
    TWO_WHEELER,
    REAR_CARGO_BIKE_LARGE,
    CARGO_EBIKE_EXTRA_LARGE,
    CARGO_EBIKE_LARGE,
    CARGO_ELECTRIC_BICYCLE,
    STANDARD_LTHREE_EV,
    CARGO_ELECTRIC_BIKE,
    CARGO_ELECTRIC_BICYCLE_SMALL;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<VehicleServiceTier> getEntries() {
        return $ENTRIES;
    }
}
