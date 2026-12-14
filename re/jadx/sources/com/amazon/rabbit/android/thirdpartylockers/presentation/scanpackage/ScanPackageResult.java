package com.amazon.rabbit.android.thirdpartylockers.presentation.scanpackage;

import com.amazon.lastmile.itinerary.models.FulfillmentStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanPackageContract.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/scanpackage/ScanPackageResult;", "", "scannableId", "", "fulfillmentStatus", "Lcom/amazon/lastmile/itinerary/models/FulfillmentStatus;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentStatus;", "<init>", "(Ljava/lang/String;Lcom/amazon/lastmile/itinerary/models/FulfillmentStatus;)V", "getScannableId", "()Ljava/lang/String;", "getFulfillmentStatus", "()Lcom/amazon/lastmile/itinerary/models/FulfillmentStatus;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanPackageResult {
    private final FulfillmentStatus fulfillmentStatus;
    private final String scannableId;

    public ScanPackageResult(String scannableId, FulfillmentStatus fulfillmentStatus) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        this.scannableId = scannableId;
        this.fulfillmentStatus = fulfillmentStatus;
    }

    public /* synthetic */ ScanPackageResult(String str, FulfillmentStatus fulfillmentStatus, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : fulfillmentStatus);
    }

    public static /* synthetic */ ScanPackageResult copy$default(ScanPackageResult scanPackageResult, String str, FulfillmentStatus fulfillmentStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scanPackageResult.scannableId;
        }
        if ((i2 & 2) != 0) {
            fulfillmentStatus = scanPackageResult.fulfillmentStatus;
        }
        return scanPackageResult.copy(str, fulfillmentStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FulfillmentStatus getFulfillmentStatus() {
        return this.fulfillmentStatus;
    }

    public final ScanPackageResult copy(String scannableId, FulfillmentStatus fulfillmentStatus) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        return new ScanPackageResult(scannableId, fulfillmentStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanPackageResult)) {
            return false;
        }
        ScanPackageResult scanPackageResult = (ScanPackageResult) other;
        return Intrinsics.areEqual(this.scannableId, scanPackageResult.scannableId) && this.fulfillmentStatus == scanPackageResult.fulfillmentStatus;
    }

    public final FulfillmentStatus getFulfillmentStatus() {
        return this.fulfillmentStatus;
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public int hashCode() {
        int iHashCode = this.scannableId.hashCode() * 31;
        FulfillmentStatus fulfillmentStatus = this.fulfillmentStatus;
        return iHashCode + (fulfillmentStatus == null ? 0 : fulfillmentStatus.hashCode());
    }

    public String toString() {
        return "ScanPackageResult(scannableId=" + this.scannableId + ", fulfillmentStatus=" + this.fulfillmentStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
