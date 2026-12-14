package com.amazon.rabbit.android.itinerary.brics.ewaybilldetails;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EWayBillDetailsContract.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/EWayBillFSPayload;", "", "scannableId", "", "filePath", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getScannableId", "()Ljava/lang/String;", "getFilePath", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EWayBillFSPayload {
    private final String filePath;
    private final String scannableId;

    public EWayBillFSPayload(String scannableId, String filePath) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.scannableId = scannableId;
        this.filePath = filePath;
    }

    public static /* synthetic */ EWayBillFSPayload copy$default(EWayBillFSPayload eWayBillFSPayload, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = eWayBillFSPayload.scannableId;
        }
        if ((i2 & 2) != 0) {
            str2 = eWayBillFSPayload.filePath;
        }
        return eWayBillFSPayload.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    public final EWayBillFSPayload copy(String scannableId, String filePath) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return new EWayBillFSPayload(scannableId, filePath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EWayBillFSPayload)) {
            return false;
        }
        EWayBillFSPayload eWayBillFSPayload = (EWayBillFSPayload) other;
        return Intrinsics.areEqual(this.scannableId, eWayBillFSPayload.scannableId) && Intrinsics.areEqual(this.filePath, eWayBillFSPayload.filePath);
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public int hashCode() {
        return this.filePath.hashCode() + (this.scannableId.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("EWayBillFSPayload(scannableId=", this.scannableId, ", filePath=", this.filePath, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
