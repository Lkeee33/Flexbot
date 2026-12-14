package com.microblink.blinkid.core.result;

import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class DriverLicenseDetailedInfo<StringType> {
    public static final Companion Companion = new Companion(0);
    public final StringType conditions;
    public final StringType endorsements;
    public final StringType restrictions;
    public final StringType vehicleClass;
    public final VehicleClassInfo<StringType>[] vehicleClassesInfo;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\b\u0010\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\t\u0010\u0007J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\n\u0010\u0007J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0011\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0012\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0013\u0010\u0010J\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0014\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/microblink/blinkid/core/result/DriverLicenseDetailedInfo$Companion;", "", "<init>", "()V", "", "nativePointer", "nativeGetRestrictions", "(J)J", "nativeGetEndorsements", "nativeGetVehicleClass", "nativeGetConditions", "", "nativeGetVehicleClassesInfo", "(J)[J", "", "nativeGetBarcodeRestrictions", "(J)Ljava/lang/String;", "nativeGetBarcodeEndorsements", "nativeGetBarcodeVehicleClass", "nativeGetBarcodeConditions", "nativeGetBarcodeVehicleClassesInfo", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        private final native String nativeGetBarcodeConditions(long nativePointer);

        private final native String nativeGetBarcodeEndorsements(long nativePointer);

        private final native String nativeGetBarcodeRestrictions(long nativePointer);

        private final native String nativeGetBarcodeVehicleClass(long nativePointer);

        private final native long[] nativeGetBarcodeVehicleClassesInfo(long nativePointer);

        private final native long nativeGetConditions(long nativePointer);

        private final native long nativeGetEndorsements(long nativePointer);

        private final native long nativeGetRestrictions(long nativePointer);

        private final native long nativeGetVehicleClass(long nativePointer);

        private final native long[] nativeGetVehicleClassesInfo(long nativePointer);

        public final DriverLicenseDetailedInfo<String> fromBarcodeDriverLicenseDetailedInfoPointer(long j2) {
            String strNativeGetBarcodeRestrictions = nativeGetBarcodeRestrictions(j2);
            String strNativeGetBarcodeEndorsements = nativeGetBarcodeEndorsements(j2);
            String strNativeGetBarcodeVehicleClass = nativeGetBarcodeVehicleClass(j2);
            String strNativeGetBarcodeConditions = nativeGetBarcodeConditions(j2);
            long[] jArrNativeGetBarcodeVehicleClassesInfo = nativeGetBarcodeVehicleClassesInfo(j2);
            ArrayList arrayList = new ArrayList(jArrNativeGetBarcodeVehicleClassesInfo.length);
            for (long j3 : jArrNativeGetBarcodeVehicleClassesInfo) {
                arrayList.add(VehicleClassInfo.Companion.fromBarcodeVehicleClassInfoPointer$blinkid_core_distribute(j3));
            }
            return new DriverLicenseDetailedInfo<>(strNativeGetBarcodeRestrictions, strNativeGetBarcodeEndorsements, strNativeGetBarcodeVehicleClass, strNativeGetBarcodeConditions, (VehicleClassInfo[]) arrayList.toArray(new VehicleClassInfo[0]));
        }

        public final DriverLicenseDetailedInfo<StringResult> fromDriverLicenseDetailedInfoPointer(long j2) {
            if (j2 == 0) {
                return null;
            }
            StringResult.Companion companion = StringResult.Companion;
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetRestrictions(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute2 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetEndorsements(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute3 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetVehicleClass(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute4 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetConditions(j2));
            long[] jArrNativeGetVehicleClassesInfo = nativeGetVehicleClassesInfo(j2);
            ArrayList arrayList = new ArrayList(jArrNativeGetVehicleClassesInfo.length);
            for (long j3 : jArrNativeGetVehicleClassesInfo) {
                arrayList.add(VehicleClassInfo.Companion.fromVehicleClassInfoPointer$blinkid_core_distribute(j3));
            }
            return new DriverLicenseDetailedInfo<>(stringResultFromStringResultPointer$blinkid_core_distribute, stringResultFromStringResultPointer$blinkid_core_distribute2, stringResultFromStringResultPointer$blinkid_core_distribute3, stringResultFromStringResultPointer$blinkid_core_distribute4, (VehicleClassInfo[]) arrayList.toArray(new VehicleClassInfo[0]));
        }
    }

    public DriverLicenseDetailedInfo(StringType stringtype, StringType stringtype2, StringType stringtype3, StringType stringtype4, VehicleClassInfo<StringType>[] vehicleClassesInfo) {
        Intrinsics.checkNotNullParameter(vehicleClassesInfo, "vehicleClassesInfo");
        this.restrictions = stringtype;
        this.endorsements = stringtype2;
        this.vehicleClass = stringtype3;
        this.conditions = stringtype4;
        this.vehicleClassesInfo = vehicleClassesInfo;
    }

    public static DriverLicenseDetailedInfo copy$default(DriverLicenseDetailedInfo driverLicenseDetailedInfo, Object obj, Object obj2, Object obj3, Object obj4, VehicleClassInfo[] vehicleClassInfoArr, int i2, Object obj5) {
        if ((i2 & 1) != 0) {
            obj = driverLicenseDetailedInfo.restrictions;
        }
        if ((i2 & 2) != 0) {
            obj2 = driverLicenseDetailedInfo.endorsements;
        }
        if ((i2 & 4) != 0) {
            obj3 = driverLicenseDetailedInfo.vehicleClass;
        }
        if ((i2 & 8) != 0) {
            obj4 = driverLicenseDetailedInfo.conditions;
        }
        if ((i2 & 16) != 0) {
            vehicleClassInfoArr = driverLicenseDetailedInfo.vehicleClassesInfo;
        }
        VehicleClassInfo[] vehicleClassesInfo = vehicleClassInfoArr;
        driverLicenseDetailedInfo.getClass();
        Intrinsics.checkNotNullParameter(vehicleClassesInfo, "vehicleClassesInfo");
        Object obj6 = obj3;
        return new DriverLicenseDetailedInfo(obj, obj2, obj6, obj4, vehicleClassesInfo);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriverLicenseDetailedInfo)) {
            return false;
        }
        DriverLicenseDetailedInfo driverLicenseDetailedInfo = (DriverLicenseDetailedInfo) obj;
        return Intrinsics.areEqual(this.restrictions, driverLicenseDetailedInfo.restrictions) && Intrinsics.areEqual(this.endorsements, driverLicenseDetailedInfo.endorsements) && Intrinsics.areEqual(this.vehicleClass, driverLicenseDetailedInfo.vehicleClass) && Intrinsics.areEqual(this.conditions, driverLicenseDetailedInfo.conditions) && Intrinsics.areEqual(this.vehicleClassesInfo, driverLicenseDetailedInfo.vehicleClassesInfo);
    }

    public final int hashCode() {
        StringType stringtype = this.restrictions;
        int iHashCode = (stringtype == null ? 0 : stringtype.hashCode()) * 31;
        StringType stringtype2 = this.endorsements;
        int iHashCode2 = (iHashCode + (stringtype2 == null ? 0 : stringtype2.hashCode())) * 31;
        StringType stringtype3 = this.vehicleClass;
        int iHashCode3 = (iHashCode2 + (stringtype3 == null ? 0 : stringtype3.hashCode())) * 31;
        StringType stringtype4 = this.conditions;
        return Arrays.hashCode(this.vehicleClassesInfo) + ((iHashCode3 + (stringtype4 != null ? stringtype4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "DriverLicenseDetailedInfo(restrictions=" + this.restrictions + ", endorsements=" + this.endorsements + ", vehicleClass=" + this.vehicleClass + ", conditions=" + this.conditions + ", vehicleClassesInfo=" + Arrays.toString(this.vehicleClassesInfo) + ')';
    }
}
