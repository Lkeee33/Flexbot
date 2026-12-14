package com.scandit.datacapture.id.data;

import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.core.internal.module.common.date.NativeDate;
import com.scandit.datacapture.id.internal.module.DateExtensionsKt;
import com.scandit.datacapture.id.internal.module.data.NativeVehicleRestriction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleRestriction.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class VehicleRestriction {
    public static final Companion Companion = new Companion(0);
    public final NativeVehicleRestriction nativeImpl;

    /* JADX INFO: compiled from: VehicleRestriction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/id/data/VehicleRestriction$Companion;", "", "<init>", "()V", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public VehicleRestriction(NativeVehicleRestriction nativeVehicleRestriction) {
        this.nativeImpl = nativeVehicleRestriction;
    }

    public static /* synthetic */ void getVehicleRestriction$annotations() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VehicleRestriction)) {
            return false;
        }
        NativeVehicleRestriction nativeVehicleRestriction = this.nativeImpl;
        String vehicleCode = nativeVehicleRestriction.getVehicleCode();
        Intrinsics.checkNotNullExpressionValue(vehicleCode, "getVehicleCode(...)");
        NativeVehicleRestriction nativeVehicleRestriction2 = ((VehicleRestriction) obj).nativeImpl;
        String vehicleCode2 = nativeVehicleRestriction2.getVehicleCode();
        Intrinsics.checkNotNullExpressionValue(vehicleCode2, "getVehicleCode(...)");
        if (!Intrinsics.areEqual(vehicleCode, vehicleCode2)) {
            return false;
        }
        String vehicleRestriction = nativeVehicleRestriction.getVehicleRestriction();
        Intrinsics.checkNotNullExpressionValue(vehicleRestriction, "getVehicleRestriction(...)");
        String vehicleRestriction2 = nativeVehicleRestriction2.getVehicleRestriction();
        Intrinsics.checkNotNullExpressionValue(vehicleRestriction2, "getVehicleRestriction(...)");
        if (!Intrinsics.areEqual(vehicleRestriction, vehicleRestriction2)) {
            return false;
        }
        NativeDate dateOfIssue = nativeVehicleRestriction.getDateOfIssue();
        Intrinsics.checkNotNullExpressionValue(dateOfIssue, "getDateOfIssue(...)");
        DateResult dateResult = DateExtensionsKt.toDateResult(dateOfIssue);
        NativeDate dateOfIssue2 = nativeVehicleRestriction2.getDateOfIssue();
        Intrinsics.checkNotNullExpressionValue(dateOfIssue2, "getDateOfIssue(...)");
        return Intrinsics.areEqual(dateResult, DateExtensionsKt.toDateResult(dateOfIssue2));
    }

    public final int hashCode() {
        NativeVehicleRestriction nativeVehicleRestriction = this.nativeImpl;
        String vehicleCode = nativeVehicleRestriction.getVehicleCode();
        Intrinsics.checkNotNullExpressionValue(vehicleCode, "getVehicleCode(...)");
        int iHashCode = (vehicleCode.hashCode() + ErrorCode.SYNC_EES) * 31;
        String vehicleRestriction = nativeVehicleRestriction.getVehicleRestriction();
        Intrinsics.checkNotNullExpressionValue(vehicleRestriction, "getVehicleRestriction(...)");
        int iHashCode2 = (vehicleRestriction.hashCode() + iHashCode) * 31;
        NativeDate dateOfIssue = nativeVehicleRestriction.getDateOfIssue();
        Intrinsics.checkNotNullExpressionValue(dateOfIssue, "getDateOfIssue(...)");
        return DateExtensionsKt.toDateResult(dateOfIssue).hashCode() + iHashCode2;
    }
}
