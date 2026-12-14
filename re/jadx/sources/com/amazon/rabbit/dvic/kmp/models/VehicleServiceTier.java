package com.amazon.rabbit.dvic.kmp.models;

import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;
import v.f$$ExternalSyntheticLambda1;

/* JADX INFO: compiled from: VehicleData.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0016\b\u0087\u0081\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/models/VehicleServiceTier;", "", "<init>", "(Ljava/lang/String;I)V", "BoxTruckSmall", "BoxTruckMedium", "BoxTruckLarge", "LargeCargoVan", "MediumCargoVan", "SmallCargoVan", "LargePassengerVehicle", "StandardCargoVan", "XlCargoVan", "MediumLowEmissionsCargoVan", "LargeLowEmissionsCargoVan", "StepVan", "StandardParcelMediumVan", "ElectricStandardCargoVan", "SmallBoxTruck", "ThreeWheeler", "Bike", "TwoWheeler", "Companion", "dvic-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public enum VehicleServiceTier {
    BoxTruckSmall,
    BoxTruckMedium,
    BoxTruckLarge,
    LargeCargoVan,
    MediumCargoVan,
    SmallCargoVan,
    LargePassengerVehicle,
    StandardCargoVan,
    XlCargoVan,
    MediumLowEmissionsCargoVan,
    LargeLowEmissionsCargoVan,
    StepVan,
    StandardParcelMediumVan,
    ElectricStandardCargoVan,
    SmallBoxTruck,
    ThreeWheeler,
    Bike,
    TwoWheeler;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new f$$ExternalSyntheticLambda1(6));

    /* JADX INFO: compiled from: VehicleData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/models/VehicleServiceTier$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/rabbit/dvic/kmp/models/VehicleServiceTier;", "dvic-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) VehicleServiceTier.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<VehicleServiceTier> serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.amazon.rabbit.dvic.kmp.models.VehicleServiceTier", values(), new String[]{"BOX_TRUCK_SMALL", "BOX_TRUCK_MEDIUM", "BOX_TRUCK_LARGE", "LARGE_CARGO_VAN", "MEDIUM_CARGO_VAN", "SMALL_CARGO_VAN", "LARGE_PASSENGER_VEHICLE", "STANDARD_CARGO_VAN", "XL_CARGO_VAN", "MEDIUM_LOW_EMISSIONS_CARGO_VAN", "LARGE_LOW_EMISSIONS_CARGO_VAN", "STEP_VAN", "STANDARD_PARCEL_MEDIUM_VAN", "ELECTRIC_STANDARD_CARGO_VAN", "SMALL_BOX_TRUCK", "THREE_WHEELER", "BIKE", "TWO_WHEELER"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null}, null);
    }

    public static EnumEntries<VehicleServiceTier> getEntries() {
        return $ENTRIES;
    }
}
