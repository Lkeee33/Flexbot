package com.amazon.rabbit.android.itinerary.brics.ewaybilldetails;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EWayBillDetailsContract.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/EWayBillS3Payload;", "", "scannableId", "", "s3Url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getScannableId", "()Ljava/lang/String;", "getS3Url", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EWayBillS3Payload {
    private final String s3Url;
    private final String scannableId;

    public EWayBillS3Payload(String scannableId, String s3Url) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(s3Url, "s3Url");
        this.scannableId = scannableId;
        this.s3Url = s3Url;
    }

    public static /* synthetic */ EWayBillS3Payload copy$default(EWayBillS3Payload eWayBillS3Payload, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = eWayBillS3Payload.scannableId;
        }
        if ((i2 & 2) != 0) {
            str2 = eWayBillS3Payload.s3Url;
        }
        return eWayBillS3Payload.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getS3Url() {
        return this.s3Url;
    }

    public final EWayBillS3Payload copy(String scannableId, String s3Url) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(s3Url, "s3Url");
        return new EWayBillS3Payload(scannableId, s3Url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EWayBillS3Payload)) {
            return false;
        }
        EWayBillS3Payload eWayBillS3Payload = (EWayBillS3Payload) other;
        return Intrinsics.areEqual(this.scannableId, eWayBillS3Payload.scannableId) && Intrinsics.areEqual(this.s3Url, eWayBillS3Payload.s3Url);
    }

    public final String getS3Url() {
        return this.s3Url;
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public int hashCode() {
        return this.s3Url.hashCode() + (this.scannableId.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("EWayBillS3Payload(scannableId=", this.scannableId, ", s3Url=", this.s3Url, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
