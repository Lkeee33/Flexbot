package com.amazon.geospatial.offline.discovery;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/AuthResponse;", "", "response", "Lcom/amazon/geospatial/offline/discovery/ResponseData;", "error", "Lcom/amazon/geospatial/offline/discovery/ErrorData;", "<init>", "(Lcom/amazon/geospatial/offline/discovery/ResponseData;Lcom/amazon/geospatial/offline/discovery/ErrorData;)V", "getResponse", "()Lcom/amazon/geospatial/offline/discovery/ResponseData;", "getError", "()Lcom/amazon/geospatial/offline/discovery/ErrorData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AuthResponse {
    private final ErrorData error;
    private final ResponseData response;

    public AuthResponse(ResponseData responseData, ErrorData errorData) {
        this.response = responseData;
        this.error = errorData;
    }

    public static /* synthetic */ AuthResponse copy$default(AuthResponse authResponse, ResponseData responseData, ErrorData errorData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            responseData = authResponse.response;
        }
        if ((i2 & 2) != 0) {
            errorData = authResponse.error;
        }
        return authResponse.copy(responseData, errorData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResponseData getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ErrorData getError() {
        return this.error;
    }

    public final AuthResponse copy(ResponseData response, ErrorData error) {
        return new AuthResponse(response, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthResponse)) {
            return false;
        }
        AuthResponse authResponse = (AuthResponse) other;
        return Intrinsics.areEqual(this.response, authResponse.response) && Intrinsics.areEqual(this.error, authResponse.error);
    }

    public final ErrorData getError() {
        return this.error;
    }

    public final ResponseData getResponse() {
        return this.response;
    }

    public int hashCode() {
        ResponseData responseData = this.response;
        int iHashCode = (responseData == null ? 0 : responseData.hashCode()) * 31;
        ErrorData errorData = this.error;
        return iHashCode + (errorData != null ? errorData.hashCode() : 0);
    }

    public String toString() {
        return "AuthResponse(response=" + this.response + ", error=" + this.error + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
