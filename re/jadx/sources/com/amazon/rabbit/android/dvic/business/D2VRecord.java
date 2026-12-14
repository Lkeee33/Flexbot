package com.amazon.rabbit.android.dvic.business;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverToVehicleLinkManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/D2VRecord;", "", "requestId", "", "sessionId", "vin", "scanTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRequestId", "()Ljava/lang/String;", "getSessionId", "getVin", "getScanTimestamp", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class D2VRecord {
    public static final int $stable = 0;
    private final String requestId;
    private final String scanTimestamp;
    private final String sessionId;
    private final String vin;

    public D2VRecord(String requestId, String sessionId, String vin, String scanTimestamp) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(scanTimestamp, "scanTimestamp");
        this.requestId = requestId;
        this.sessionId = sessionId;
        this.vin = vin;
        this.scanTimestamp = scanTimestamp;
    }

    public static /* synthetic */ D2VRecord copy$default(D2VRecord d2VRecord, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = d2VRecord.requestId;
        }
        if ((i2 & 2) != 0) {
            str2 = d2VRecord.sessionId;
        }
        if ((i2 & 4) != 0) {
            str3 = d2VRecord.vin;
        }
        if ((i2 & 8) != 0) {
            str4 = d2VRecord.scanTimestamp;
        }
        return d2VRecord.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getScanTimestamp() {
        return this.scanTimestamp;
    }

    public final D2VRecord copy(String requestId, String sessionId, String vin, String scanTimestamp) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(scanTimestamp, "scanTimestamp");
        return new D2VRecord(requestId, sessionId, vin, scanTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof D2VRecord)) {
            return false;
        }
        D2VRecord d2VRecord = (D2VRecord) other;
        return Intrinsics.areEqual(this.requestId, d2VRecord.requestId) && Intrinsics.areEqual(this.sessionId, d2VRecord.sessionId) && Intrinsics.areEqual(this.vin, d2VRecord.vin) && Intrinsics.areEqual(this.scanTimestamp, d2VRecord.scanTimestamp);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getScanTimestamp() {
        return this.scanTimestamp;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getVin() {
        return this.vin;
    }

    public int hashCode() {
        return this.scanTimestamp.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.requestId.hashCode() * 31, 31, this.sessionId), 31, this.vin);
    }

    public String toString() {
        String str = this.requestId;
        String str2 = this.sessionId;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("D2VRecord(requestId=", str, ", sessionId=", str2, ", vin="), this.vin, ", scanTimestamp=", this.scanTimestamp, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
