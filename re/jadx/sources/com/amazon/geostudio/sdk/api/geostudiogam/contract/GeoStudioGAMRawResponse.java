package com.amazon.geostudio.sdk.api.geostudiogam.contract;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.facebook.react.ReactNativeHost$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeoStudioGAMRawResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/geostudio/sdk/api/geostudiogam/contract/GeoStudioGAMRawResponse;", "", "statusCode", "", ExtendedNewsfeedRow.BODY, "", "<init>", "(ILjava/lang/String;)V", "getStatusCode", "()I", "getBody", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeoStudioGAMRawResponse {
    private final String body;
    private final int statusCode;

    public GeoStudioGAMRawResponse(int i2, String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.statusCode = i2;
        this.body = body;
    }

    public static /* synthetic */ GeoStudioGAMRawResponse copy$default(GeoStudioGAMRawResponse geoStudioGAMRawResponse, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = geoStudioGAMRawResponse.statusCode;
        }
        if ((i3 & 2) != 0) {
            str = geoStudioGAMRawResponse.body;
        }
        return geoStudioGAMRawResponse.copy(i2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    public final GeoStudioGAMRawResponse copy(int statusCode, String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return new GeoStudioGAMRawResponse(statusCode, body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeoStudioGAMRawResponse)) {
            return false;
        }
        GeoStudioGAMRawResponse geoStudioGAMRawResponse = (GeoStudioGAMRawResponse) other;
        return this.statusCode == geoStudioGAMRawResponse.statusCode && Intrinsics.areEqual(this.body, geoStudioGAMRawResponse.body);
    }

    public final String getBody() {
        return this.body;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        return this.body.hashCode() + (Integer.hashCode(this.statusCode) * 31);
    }

    public String toString() {
        return ReactNativeHost$$ExternalSyntheticLambda0.m(this.statusCode, "GeoStudioGAMRawResponse(statusCode=", ", body=", this.body, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
