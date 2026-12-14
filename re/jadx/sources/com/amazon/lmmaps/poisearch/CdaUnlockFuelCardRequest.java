package com.amazon.lmmaps.poisearch;

import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CdaService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/amazon/lmmaps/poisearch/CdaUnlockFuelCardRequest;", "", "vin", "", "siteNum", "requestUuid", "fuelSessionType", RabbitGeoStudioLaunchContext.PARAM_USER_ID, "requestMetadata", "Lcom/amazon/lmmaps/poisearch/CdaRequestMetadata;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/lmmaps/poisearch/CdaRequestMetadata;)V", "getVin", "()Ljava/lang/String;", "getSiteNum", "getRequestUuid", "getFuelSessionType", "getUserId", "getRequestMetadata", "()Lcom/amazon/lmmaps/poisearch/CdaRequestMetadata;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CdaUnlockFuelCardRequest {
    private final String fuelSessionType;
    private final CdaRequestMetadata requestMetadata;
    private final String requestUuid;
    private final String siteNum;
    private final String userId;
    private final String vin;

    public CdaUnlockFuelCardRequest(String vin, String siteNum, String requestUuid, String fuelSessionType, String userId, CdaRequestMetadata requestMetadata) {
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(siteNum, "siteNum");
        Intrinsics.checkNotNullParameter(requestUuid, "requestUuid");
        Intrinsics.checkNotNullParameter(fuelSessionType, "fuelSessionType");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        this.vin = vin;
        this.siteNum = siteNum;
        this.requestUuid = requestUuid;
        this.fuelSessionType = fuelSessionType;
        this.userId = userId;
        this.requestMetadata = requestMetadata;
    }

    public /* synthetic */ CdaUnlockFuelCardRequest(String str, String str2, String str3, String str4, String str5, CdaRequestMetadata cdaRequestMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? "O" : str4, (i2 & 16) != 0 ? "1234" : str5, cdaRequestMetadata);
    }

    public static /* synthetic */ CdaUnlockFuelCardRequest copy$default(CdaUnlockFuelCardRequest cdaUnlockFuelCardRequest, String str, String str2, String str3, String str4, String str5, CdaRequestMetadata cdaRequestMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cdaUnlockFuelCardRequest.vin;
        }
        if ((i2 & 2) != 0) {
            str2 = cdaUnlockFuelCardRequest.siteNum;
        }
        if ((i2 & 4) != 0) {
            str3 = cdaUnlockFuelCardRequest.requestUuid;
        }
        if ((i2 & 8) != 0) {
            str4 = cdaUnlockFuelCardRequest.fuelSessionType;
        }
        if ((i2 & 16) != 0) {
            str5 = cdaUnlockFuelCardRequest.userId;
        }
        if ((i2 & 32) != 0) {
            cdaRequestMetadata = cdaUnlockFuelCardRequest.requestMetadata;
        }
        String str6 = str5;
        CdaRequestMetadata cdaRequestMetadata2 = cdaRequestMetadata;
        return cdaUnlockFuelCardRequest.copy(str, str2, str3, str4, str6, cdaRequestMetadata2);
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
    public final String getRequestUuid() {
        return this.requestUuid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFuelSessionType() {
        return this.fuelSessionType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CdaRequestMetadata getRequestMetadata() {
        return this.requestMetadata;
    }

    public final CdaUnlockFuelCardRequest copy(String vin, String siteNum, String requestUuid, String fuelSessionType, String userId, CdaRequestMetadata requestMetadata) {
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(siteNum, "siteNum");
        Intrinsics.checkNotNullParameter(requestUuid, "requestUuid");
        Intrinsics.checkNotNullParameter(fuelSessionType, "fuelSessionType");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        return new CdaUnlockFuelCardRequest(vin, siteNum, requestUuid, fuelSessionType, userId, requestMetadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CdaUnlockFuelCardRequest)) {
            return false;
        }
        CdaUnlockFuelCardRequest cdaUnlockFuelCardRequest = (CdaUnlockFuelCardRequest) other;
        return Intrinsics.areEqual(this.vin, cdaUnlockFuelCardRequest.vin) && Intrinsics.areEqual(this.siteNum, cdaUnlockFuelCardRequest.siteNum) && Intrinsics.areEqual(this.requestUuid, cdaUnlockFuelCardRequest.requestUuid) && Intrinsics.areEqual(this.fuelSessionType, cdaUnlockFuelCardRequest.fuelSessionType) && Intrinsics.areEqual(this.userId, cdaUnlockFuelCardRequest.userId) && Intrinsics.areEqual(this.requestMetadata, cdaUnlockFuelCardRequest.requestMetadata);
    }

    public final String getFuelSessionType() {
        return this.fuelSessionType;
    }

    public final CdaRequestMetadata getRequestMetadata() {
        return this.requestMetadata;
    }

    public final String getRequestUuid() {
        return this.requestUuid;
    }

    public final String getSiteNum() {
        return this.siteNum;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getVin() {
        return this.vin;
    }

    public int hashCode() {
        return this.requestMetadata.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.vin.hashCode() * 31, 31, this.siteNum), 31, this.requestUuid), 31, this.fuelSessionType), 31, this.userId);
    }

    public String toString() {
        String str = this.vin;
        String str2 = this.siteNum;
        String str3 = this.requestUuid;
        String str4 = this.fuelSessionType;
        String str5 = this.userId;
        CdaRequestMetadata cdaRequestMetadata = this.requestMetadata;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CdaUnlockFuelCardRequest(vin=", str, ", siteNum=", str2, ", requestUuid=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", fuelSessionType=", str4, ", userId=");
        sbM.append(str5);
        sbM.append(", requestMetadata=");
        sbM.append(cdaRequestMetadata);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
