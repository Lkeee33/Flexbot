package com.amazon.rabbit.dvic.kmp.impl.util;

import com.amazon.rabbit.dvic.kmp.models.VehicleServiceTier;
import com.amazon.rabbit.dvic.kmp.models.VehicleType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: VehicleTypeMapping.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0000¨\u0006\u0003"}, d2 = {"toVehicleType", "Lcom/amazon/rabbit/dvic/kmp/models/VehicleType;", "Lcom/amazon/rabbit/dvic/kmp/models/VehicleServiceTier;", "dvic-impl.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VehicleTypeMappingKt {

    /* JADX INFO: compiled from: VehicleTypeMapping.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VehicleServiceTier.values().length];
            try {
                iArr[VehicleServiceTier.BoxTruckSmall.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VehicleServiceTier.BoxTruckMedium.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VehicleServiceTier.BoxTruckLarge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VehicleServiceTier.LargeCargoVan.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VehicleServiceTier.MediumCargoVan.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VehicleServiceTier.SmallCargoVan.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VehicleServiceTier.LargePassengerVehicle.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[VehicleServiceTier.StandardCargoVan.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[VehicleServiceTier.XlCargoVan.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[VehicleServiceTier.MediumLowEmissionsCargoVan.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[VehicleServiceTier.LargeLowEmissionsCargoVan.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[VehicleServiceTier.StepVan.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[VehicleServiceTier.StandardParcelMediumVan.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[VehicleServiceTier.ElectricStandardCargoVan.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[VehicleServiceTier.SmallBoxTruck.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[VehicleServiceTier.ThreeWheeler.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[VehicleServiceTier.Bike.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[VehicleServiceTier.TwoWheeler.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final VehicleType toVehicleType(VehicleServiceTier vehicleServiceTier) {
        switch (vehicleServiceTier == null ? -1 : WhenMappings.$EnumSwitchMapping$0[vehicleServiceTier.ordinal()]) {
            case -1:
                return VehicleType.Van;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return VehicleType.BoxTruck;
            case 2:
                return VehicleType.BoxTruck;
            case 3:
                return VehicleType.BoxTruck;
            case 4:
                return VehicleType.Van;
            case 5:
                return VehicleType.Van;
            case 6:
                return VehicleType.Van;
            case 7:
                return VehicleType.Van;
            case 8:
                return VehicleType.Van;
            case 9:
                return VehicleType.Van;
            case 10:
                return VehicleType.Van;
            case 11:
                return VehicleType.Van;
            case 12:
                return VehicleType.StepVan;
            case 13:
                return VehicleType.Van;
            case 14:
                return VehicleType.Van;
            case 15:
                return VehicleType.ThreeWheeler;
            case 16:
                return VehicleType.ThreeWheeler;
            case 17:
                return VehicleType.TwoWheeler;
            case 18:
                return VehicleType.TwoWheeler;
        }
    }
}
