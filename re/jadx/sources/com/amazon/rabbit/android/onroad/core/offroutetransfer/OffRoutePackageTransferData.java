package com.amazon.rabbit.android.onroad.core.offroutetransfer;

import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OffRoutePackageTransferData.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003JM\u0010\u0018\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/offroutetransfer/OffRoutePackageTransferData;", "", "scanRecords", "", "", "Lcom/amazon/rabbit/android/onroad/core/offroutetransfer/OffRouteScanRecord;", "transferRecords", "Lcom/amazon/rabbit/android/onroad/core/offroutetransfer/OffRouteTransferRecord;", "constraint", "Lcom/amazon/rabbit/android/onroad/core/offroutetransfer/OffRouteConstraintRecord;", "routeId", "<init>", "(Ljava/util/Map;Ljava/util/Map;Lcom/amazon/rabbit/android/onroad/core/offroutetransfer/OffRouteConstraintRecord;Ljava/lang/String;)V", "getScanRecords", "()Ljava/util/Map;", "getTransferRecords", "getConstraint", "()Lcom/amazon/rabbit/android/onroad/core/offroutetransfer/OffRouteConstraintRecord;", "getRouteId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OffRoutePackageTransferData {
    private final OffRouteConstraintRecord constraint;
    private final String routeId;
    private final Map<String, OffRouteScanRecord> scanRecords;
    private final Map<String, OffRouteTransferRecord> transferRecords;

    public OffRoutePackageTransferData() {
        this(null, null, null, null, 15, null);
    }

    public OffRoutePackageTransferData(Map<String, OffRouteScanRecord> scanRecords, Map<String, OffRouteTransferRecord> transferRecords, OffRouteConstraintRecord offRouteConstraintRecord, String str) {
        Intrinsics.checkNotNullParameter(scanRecords, "scanRecords");
        Intrinsics.checkNotNullParameter(transferRecords, "transferRecords");
        this.scanRecords = scanRecords;
        this.transferRecords = transferRecords;
        this.constraint = offRouteConstraintRecord;
        this.routeId = str;
    }

    public /* synthetic */ OffRoutePackageTransferData(Map map, Map map2, OffRouteConstraintRecord offRouteConstraintRecord, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? MapsKt__MapsKt.emptyMap() : map, (i2 & 2) != 0 ? MapsKt__MapsKt.emptyMap() : map2, (i2 & 4) != 0 ? null : offRouteConstraintRecord, (i2 & 8) != 0 ? null : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OffRoutePackageTransferData copy$default(OffRoutePackageTransferData offRoutePackageTransferData, Map map, Map map2, OffRouteConstraintRecord offRouteConstraintRecord, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = offRoutePackageTransferData.scanRecords;
        }
        if ((i2 & 2) != 0) {
            map2 = offRoutePackageTransferData.transferRecords;
        }
        if ((i2 & 4) != 0) {
            offRouteConstraintRecord = offRoutePackageTransferData.constraint;
        }
        if ((i2 & 8) != 0) {
            str = offRoutePackageTransferData.routeId;
        }
        return offRoutePackageTransferData.copy(map, map2, offRouteConstraintRecord, str);
    }

    public final Map<String, OffRouteScanRecord> component1() {
        return this.scanRecords;
    }

    public final Map<String, OffRouteTransferRecord> component2() {
        return this.transferRecords;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OffRouteConstraintRecord getConstraint() {
        return this.constraint;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    public final OffRoutePackageTransferData copy(Map<String, OffRouteScanRecord> scanRecords, Map<String, OffRouteTransferRecord> transferRecords, OffRouteConstraintRecord constraint, String routeId) {
        Intrinsics.checkNotNullParameter(scanRecords, "scanRecords");
        Intrinsics.checkNotNullParameter(transferRecords, "transferRecords");
        return new OffRoutePackageTransferData(scanRecords, transferRecords, constraint, routeId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OffRoutePackageTransferData)) {
            return false;
        }
        OffRoutePackageTransferData offRoutePackageTransferData = (OffRoutePackageTransferData) other;
        return Intrinsics.areEqual(this.scanRecords, offRoutePackageTransferData.scanRecords) && Intrinsics.areEqual(this.transferRecords, offRoutePackageTransferData.transferRecords) && Intrinsics.areEqual(this.constraint, offRoutePackageTransferData.constraint) && Intrinsics.areEqual(this.routeId, offRoutePackageTransferData.routeId);
    }

    public final OffRouteConstraintRecord getConstraint() {
        return this.constraint;
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final Map<String, OffRouteScanRecord> getScanRecords() {
        return this.scanRecords;
    }

    public final Map<String, OffRouteTransferRecord> getTransferRecords() {
        return this.transferRecords;
    }

    public int hashCode() {
        int iM = DoubleList$$ExternalSyntheticOutline0.m(this.transferRecords, this.scanRecords.hashCode() * 31, 31);
        OffRouteConstraintRecord offRouteConstraintRecord = this.constraint;
        int iHashCode = (iM + (offRouteConstraintRecord == null ? 0 : offRouteConstraintRecord.hashCode())) * 31;
        String str = this.routeId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "OffRoutePackageTransferData(scanRecords=" + this.scanRecords + ", transferRecords=" + this.transferRecords + ", constraint=" + this.constraint + ", routeId=" + this.routeId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
