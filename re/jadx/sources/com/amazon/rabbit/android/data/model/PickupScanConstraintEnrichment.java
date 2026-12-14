package com.amazon.rabbit.android.data.model;

import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupScanConstraintsEnrichment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/data/model/PickupScanConstraintEnrichment;", "", "scanType", "Lcom/amazon/rabbit/android/data/model/PickupScanConstraintTypeEnrichment;", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "", "", "<init>", "(Lcom/amazon/rabbit/android/data/model/PickupScanConstraintTypeEnrichment;Ljava/util/List;)V", "getScanType", "()Lcom/amazon/rabbit/android/data/model/PickupScanConstraintTypeEnrichment;", "getScannableIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PickupScanConstraintEnrichment {
    private final PickupScanConstraintTypeEnrichment scanType;
    private final List<String> scannableIds;

    public PickupScanConstraintEnrichment(PickupScanConstraintTypeEnrichment scanType, List<String> scannableIds) {
        Intrinsics.checkNotNullParameter(scanType, "scanType");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        this.scanType = scanType;
        this.scannableIds = scannableIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PickupScanConstraintEnrichment copy$default(PickupScanConstraintEnrichment pickupScanConstraintEnrichment, PickupScanConstraintTypeEnrichment pickupScanConstraintTypeEnrichment, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            pickupScanConstraintTypeEnrichment = pickupScanConstraintEnrichment.scanType;
        }
        if ((i2 & 2) != 0) {
            list = pickupScanConstraintEnrichment.scannableIds;
        }
        return pickupScanConstraintEnrichment.copy(pickupScanConstraintTypeEnrichment, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PickupScanConstraintTypeEnrichment getScanType() {
        return this.scanType;
    }

    public final List<String> component2() {
        return this.scannableIds;
    }

    public final PickupScanConstraintEnrichment copy(PickupScanConstraintTypeEnrichment scanType, List<String> scannableIds) {
        Intrinsics.checkNotNullParameter(scanType, "scanType");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        return new PickupScanConstraintEnrichment(scanType, scannableIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupScanConstraintEnrichment)) {
            return false;
        }
        PickupScanConstraintEnrichment pickupScanConstraintEnrichment = (PickupScanConstraintEnrichment) other;
        return this.scanType == pickupScanConstraintEnrichment.scanType && Intrinsics.areEqual(this.scannableIds, pickupScanConstraintEnrichment.scannableIds);
    }

    public final PickupScanConstraintTypeEnrichment getScanType() {
        return this.scanType;
    }

    public final List<String> getScannableIds() {
        return this.scannableIds;
    }

    public int hashCode() {
        return this.scannableIds.hashCode() + (this.scanType.hashCode() * 31);
    }

    public String toString() {
        return "PickupScanConstraintEnrichment(scanType=" + this.scanType + ", scannableIds=" + this.scannableIds + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
