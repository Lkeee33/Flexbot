package com.amazon.lmmaps.poisearch;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiSearchService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/lmmaps/poisearch/UnlockFuelCardRequest;", "", "vin", "", "siteNum", "requestId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVin", "()Ljava/lang/String;", "getSiteNum", "getRequestId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UnlockFuelCardRequest {
    private final String requestId;
    private final String siteNum;
    private final String vin;

    public UnlockFuelCardRequest(String vin, String siteNum, String str) {
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(siteNum, "siteNum");
        this.vin = vin;
        this.siteNum = siteNum;
        this.requestId = str;
    }

    public static /* synthetic */ UnlockFuelCardRequest copy$default(UnlockFuelCardRequest unlockFuelCardRequest, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = unlockFuelCardRequest.vin;
        }
        if ((i2 & 2) != 0) {
            str2 = unlockFuelCardRequest.siteNum;
        }
        if ((i2 & 4) != 0) {
            str3 = unlockFuelCardRequest.requestId;
        }
        return unlockFuelCardRequest.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSiteNum() {
        return this.siteNum;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    public final UnlockFuelCardRequest copy(String vin, String siteNum, String requestId) {
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(siteNum, "siteNum");
        return new UnlockFuelCardRequest(vin, siteNum, requestId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnlockFuelCardRequest)) {
            return false;
        }
        UnlockFuelCardRequest unlockFuelCardRequest = (UnlockFuelCardRequest) other;
        return Intrinsics.areEqual(this.vin, unlockFuelCardRequest.vin) && Intrinsics.areEqual(this.siteNum, unlockFuelCardRequest.siteNum) && Intrinsics.areEqual(this.requestId, unlockFuelCardRequest.requestId);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getSiteNum() {
        return this.siteNum;
    }

    public final String getVin() {
        return this.vin;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.vin.hashCode() * 31, 31, this.siteNum);
        String str = this.requestId;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.vin;
        String str2 = this.siteNum;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("UnlockFuelCardRequest(vin=", str, ", siteNum=", str2, ", requestId="), this.requestId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
