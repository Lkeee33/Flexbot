package com.microblink.blinkid.core.result;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class VehicleClassInfo<StringType> {
    public static final Companion Companion = new Companion(0);
    public final DateResult<StringType> effectiveDate;
    public final DateResult<StringType> expiryDate;
    public final StringType licenceType;
    public final StringType vehicleClass;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\b\u0010\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\t\u0010\u0007J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\n\u0010\u0007J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u000e\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u000f\u0010\u0007J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/microblink/blinkid/core/result/VehicleClassInfo$Companion;", "", "<init>", "()V", "", "nativePointer", "nativeGetVehicleClass", "(J)J", "nativeGetLicenceType", "nativeGetEffectiveDate", "nativeGetExpiryDate", "", "nativeGetBarcodeVehicleClass", "(J)Ljava/lang/String;", "nativeGetBarcodeLicenceType", "nativeGetBarcodeEffectiveDate", "nativeGetBarcodeExpiryDate", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        private final native long nativeGetBarcodeEffectiveDate(long nativePointer);

        private final native long nativeGetBarcodeExpiryDate(long nativePointer);

        private final native String nativeGetBarcodeLicenceType(long nativePointer);

        private final native String nativeGetBarcodeVehicleClass(long nativePointer);

        private final native long nativeGetEffectiveDate(long nativePointer);

        private final native long nativeGetExpiryDate(long nativePointer);

        private final native long nativeGetLicenceType(long nativePointer);

        private final native long nativeGetVehicleClass(long nativePointer);

        public final VehicleClassInfo<String> fromBarcodeVehicleClassInfoPointer$blinkid_core_distribute(long j2) {
            String strNativeGetBarcodeVehicleClass = nativeGetBarcodeVehicleClass(j2);
            String strNativeGetBarcodeLicenceType = nativeGetBarcodeLicenceType(j2);
            DateResult.Companion companion = DateResult.Companion;
            return new VehicleClassInfo<>(strNativeGetBarcodeVehicleClass, strNativeGetBarcodeLicenceType, companion.fromSimpleStringDateResultPointer$blinkid_core_distribute(nativeGetBarcodeEffectiveDate(j2)), companion.fromSimpleStringDateResultPointer$blinkid_core_distribute(nativeGetBarcodeExpiryDate(j2)));
        }

        public final VehicleClassInfo<StringResult> fromVehicleClassInfoPointer$blinkid_core_distribute(long j2) {
            StringResult.Companion companion = StringResult.Companion;
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetVehicleClass(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute2 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetLicenceType(j2));
            DateResult.Companion companion2 = DateResult.Companion;
            return new VehicleClassInfo<>(stringResultFromStringResultPointer$blinkid_core_distribute, stringResultFromStringResultPointer$blinkid_core_distribute2, companion2.fromDateResultPointer$blinkid_core_distribute(nativeGetEffectiveDate(j2)), companion2.fromDateResultPointer$blinkid_core_distribute(nativeGetExpiryDate(j2)));
        }
    }

    public VehicleClassInfo(StringType stringtype, StringType stringtype2, DateResult<StringType> dateResult, DateResult<StringType> dateResult2) {
        this.vehicleClass = stringtype;
        this.licenceType = stringtype2;
        this.effectiveDate = dateResult;
        this.expiryDate = dateResult2;
    }

    public static VehicleClassInfo copy$default(VehicleClassInfo vehicleClassInfo, Object obj, Object obj2, DateResult dateResult, DateResult dateResult2, int i2, Object obj3) {
        if ((i2 & 1) != 0) {
            obj = vehicleClassInfo.vehicleClass;
        }
        if ((i2 & 2) != 0) {
            obj2 = vehicleClassInfo.licenceType;
        }
        if ((i2 & 4) != 0) {
            dateResult = vehicleClassInfo.effectiveDate;
        }
        if ((i2 & 8) != 0) {
            dateResult2 = vehicleClassInfo.expiryDate;
        }
        vehicleClassInfo.getClass();
        return new VehicleClassInfo(obj, obj2, dateResult, dateResult2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VehicleClassInfo)) {
            return false;
        }
        VehicleClassInfo vehicleClassInfo = (VehicleClassInfo) obj;
        return Intrinsics.areEqual(this.vehicleClass, vehicleClassInfo.vehicleClass) && Intrinsics.areEqual(this.licenceType, vehicleClassInfo.licenceType) && Intrinsics.areEqual(this.effectiveDate, vehicleClassInfo.effectiveDate) && Intrinsics.areEqual(this.expiryDate, vehicleClassInfo.expiryDate);
    }

    public final int hashCode() {
        StringType stringtype = this.vehicleClass;
        int iHashCode = (stringtype == null ? 0 : stringtype.hashCode()) * 31;
        StringType stringtype2 = this.licenceType;
        int iHashCode2 = (iHashCode + (stringtype2 == null ? 0 : stringtype2.hashCode())) * 31;
        DateResult<StringType> dateResult = this.effectiveDate;
        int iHashCode3 = (iHashCode2 + (dateResult == null ? 0 : dateResult.hashCode())) * 31;
        DateResult<StringType> dateResult2 = this.expiryDate;
        return iHashCode3 + (dateResult2 != null ? dateResult2.hashCode() : 0);
    }

    public final String toString() {
        return "VehicleClassInfo(vehicleClass=" + this.vehicleClass + ", licenceType=" + this.licenceType + ", effectiveDate=" + this.effectiveDate + ", expiryDate=" + this.expiryDate + ')';
    }
}
