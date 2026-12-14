package com.amazon.rabbit.android.onroad.utdagent;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UTDAgentModels.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/onroad/utdagent/UTDRequestData;", "", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "", "reason", "stopId", "substopId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEventType", "()Ljava/lang/String;", "getReason", "getStopId", "getSubstopId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UTDRequestData {
    private final String eventType;
    private final String reason;
    private final String stopId;
    private final String substopId;

    public UTDRequestData(String eventType, String reason, String stopId, String substopId) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        this.eventType = eventType;
        this.reason = reason;
        this.stopId = stopId;
        this.substopId = substopId;
    }

    public static /* synthetic */ UTDRequestData copy$default(UTDRequestData uTDRequestData, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = uTDRequestData.eventType;
        }
        if ((i2 & 2) != 0) {
            str2 = uTDRequestData.reason;
        }
        if ((i2 & 4) != 0) {
            str3 = uTDRequestData.stopId;
        }
        if ((i2 & 8) != 0) {
            str4 = uTDRequestData.substopId;
        }
        return uTDRequestData.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubstopId() {
        return this.substopId;
    }

    public final UTDRequestData copy(String eventType, String reason, String stopId, String substopId) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        return new UTDRequestData(eventType, reason, stopId, substopId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UTDRequestData)) {
            return false;
        }
        UTDRequestData uTDRequestData = (UTDRequestData) other;
        return Intrinsics.areEqual(this.eventType, uTDRequestData.eventType) && Intrinsics.areEqual(this.reason, uTDRequestData.reason) && Intrinsics.areEqual(this.stopId, uTDRequestData.stopId) && Intrinsics.areEqual(this.substopId, uTDRequestData.substopId);
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final String getSubstopId() {
        return this.substopId;
    }

    public int hashCode() {
        return this.substopId.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.eventType.hashCode() * 31, 31, this.reason), 31, this.stopId);
    }

    public String toString() {
        String str = this.eventType;
        String str2 = this.reason;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("UTDRequestData(eventType=", str, ", reason=", str2, ", stopId="), this.stopId, ", substopId=", this.substopId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
