package com.amazon.geospatial.offline.discovery;

import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/SuccessResponse;", "", "token", "", "expirationTimestampEpoch", "", "<init>", "(Ljava/lang/String;J)V", "getToken", "()Ljava/lang/String;", "getExpirationTimestampEpoch", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SuccessResponse {
    private final long expirationTimestampEpoch;
    private final String token;

    public SuccessResponse(String token, long j2) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.token = token;
        this.expirationTimestampEpoch = j2;
    }

    public static /* synthetic */ SuccessResponse copy$default(SuccessResponse successResponse, String str, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = successResponse.token;
        }
        if ((i2 & 2) != 0) {
            j2 = successResponse.expirationTimestampEpoch;
        }
        return successResponse.copy(str, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getExpirationTimestampEpoch() {
        return this.expirationTimestampEpoch;
    }

    public final SuccessResponse copy(String token, long expirationTimestampEpoch) {
        Intrinsics.checkNotNullParameter(token, "token");
        return new SuccessResponse(token, expirationTimestampEpoch);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuccessResponse)) {
            return false;
        }
        SuccessResponse successResponse = (SuccessResponse) other;
        return Intrinsics.areEqual(this.token, successResponse.token) && this.expirationTimestampEpoch == successResponse.expirationTimestampEpoch;
    }

    public final long getExpirationTimestampEpoch() {
        return this.expirationTimestampEpoch;
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return Long.hashCode(this.expirationTimestampEpoch) + (this.token.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(this.expirationTimestampEpoch, "SuccessResponse(token=", this.token, ", expirationTimestampEpoch=");
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
