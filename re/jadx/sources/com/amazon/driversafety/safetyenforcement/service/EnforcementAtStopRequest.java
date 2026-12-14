package com.amazon.driversafety.safetyenforcement.service;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.safety.telematics.alert.telemetryalertpayload.TelemetryAlertPayloadKey;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: DriverSafetyEnforcementAtStopServicePayload.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/service/EnforcementAtStopRequest;", "", TelemetryAlertPayloadKey.START_TIMESTAMP, "", "endTimestamp", "<init>", "(JJ)V", "getStartTimestamp", "()J", "getEndTimestamp", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EnforcementAtStopRequest {
    private final long endTimestamp;
    private final long startTimestamp;

    public EnforcementAtStopRequest(long j2, long j3) {
        this.startTimestamp = j2;
        this.endTimestamp = j3;
    }

    public static /* synthetic */ EnforcementAtStopRequest copy$default(EnforcementAtStopRequest enforcementAtStopRequest, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = enforcementAtStopRequest.startTimestamp;
        }
        if ((i2 & 2) != 0) {
            j3 = enforcementAtStopRequest.endTimestamp;
        }
        return enforcementAtStopRequest.copy(j2, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStartTimestamp() {
        return this.startTimestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEndTimestamp() {
        return this.endTimestamp;
    }

    public final EnforcementAtStopRequest copy(long startTimestamp, long endTimestamp) {
        return new EnforcementAtStopRequest(startTimestamp, endTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnforcementAtStopRequest)) {
            return false;
        }
        EnforcementAtStopRequest enforcementAtStopRequest = (EnforcementAtStopRequest) other;
        return this.startTimestamp == enforcementAtStopRequest.startTimestamp && this.endTimestamp == enforcementAtStopRequest.endTimestamp;
    }

    public final long getEndTimestamp() {
        return this.endTimestamp;
    }

    public final long getStartTimestamp() {
        return this.startTimestamp;
    }

    public int hashCode() {
        return Long.hashCode(this.endTimestamp) + (Long.hashCode(this.startTimestamp) * 31);
    }

    public String toString() {
        return PendingValue$$ExternalSyntheticOutline0.m(this.endTimestamp, CrashDetailKeys.CLOSED_PARENTHESIS, CCMParameters$$ExternalSyntheticOutline0.m(this.startTimestamp, "EnforcementAtStopRequest(startTimestamp=", ", endTimestamp="));
    }
}
