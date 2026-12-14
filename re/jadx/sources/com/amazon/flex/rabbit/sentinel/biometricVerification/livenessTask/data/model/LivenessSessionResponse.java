package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivenessSessionResponse.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessSessionResponse;", "", "requestId", "", "response", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse;", "<init>", "(Ljava/lang/String;Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse;)V", "getRequestId", "()Ljava/lang/String;", "getResponse", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LivenessSessionResponse {
    public static final int $stable = 0;
    private final String requestId;
    private final LivenessResponse response;

    public LivenessSessionResponse(String requestId, LivenessResponse response) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(response, "response");
        this.requestId = requestId;
        this.response = response;
    }

    public static /* synthetic */ LivenessSessionResponse copy$default(LivenessSessionResponse livenessSessionResponse, String str, LivenessResponse livenessResponse, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = livenessSessionResponse.requestId;
        }
        if ((i2 & 2) != 0) {
            livenessResponse = livenessSessionResponse.response;
        }
        return livenessSessionResponse.copy(str, livenessResponse);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LivenessResponse getResponse() {
        return this.response;
    }

    public final LivenessSessionResponse copy(String requestId, LivenessResponse response) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(response, "response");
        return new LivenessSessionResponse(requestId, response);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LivenessSessionResponse)) {
            return false;
        }
        LivenessSessionResponse livenessSessionResponse = (LivenessSessionResponse) other;
        return Intrinsics.areEqual(this.requestId, livenessSessionResponse.requestId) && Intrinsics.areEqual(this.response, livenessSessionResponse.response);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final LivenessResponse getResponse() {
        return this.response;
    }

    public int hashCode() {
        return this.response.hashCode() + (this.requestId.hashCode() * 31);
    }

    public String toString() {
        return "LivenessSessionResponse(requestId=" + this.requestId + ", response=" + this.response + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
