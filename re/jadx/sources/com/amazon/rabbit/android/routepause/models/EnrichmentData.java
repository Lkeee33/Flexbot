package com.amazon.rabbit.android.routepause.models;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.parser.CLElement$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: EnrichmentData.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\bHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/routepause/models/EnrichmentData;", "", Extras.INSTANT_OFFER_START_TIME, "", "endTime", "enforcementName", "", ExtendedNewsfeedRow.PRIORITY, "", "metadata", "Lcom/google/gson/JsonObject;", "<init>", "(JJLjava/lang/String;ILcom/google/gson/JsonObject;)V", "getStartTime", "()J", "getEndTime", "getEnforcementName", "()Ljava/lang/String;", "getPriority", "()I", "getMetadata", "()Lcom/google/gson/JsonObject;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidRoutePause_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EnrichmentData {
    private final long endTime;
    private final String enforcementName;
    private final JsonObject metadata;
    private final int priority;
    private final long startTime;

    public EnrichmentData(long j2, long j3, String enforcementName, int i2, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(enforcementName, "enforcementName");
        this.startTime = j2;
        this.endTime = j3;
        this.enforcementName = enforcementName;
        this.priority = i2;
        this.metadata = jsonObject;
    }

    public static /* synthetic */ EnrichmentData copy$default(EnrichmentData enrichmentData, long j2, long j3, String str, int i2, JsonObject jsonObject, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j2 = enrichmentData.startTime;
        }
        long j4 = j2;
        if ((i3 & 2) != 0) {
            j3 = enrichmentData.endTime;
        }
        long j5 = j3;
        if ((i3 & 4) != 0) {
            str = enrichmentData.enforcementName;
        }
        String str2 = str;
        if ((i3 & 8) != 0) {
            i2 = enrichmentData.priority;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            jsonObject = enrichmentData.metadata;
        }
        return enrichmentData.copy(j4, j5, str2, i4, jsonObject);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEnforcementName() {
        return this.enforcementName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final JsonObject getMetadata() {
        return this.metadata;
    }

    public final EnrichmentData copy(long startTime, long endTime, String enforcementName, int priority, JsonObject metadata) {
        Intrinsics.checkNotNullParameter(enforcementName, "enforcementName");
        return new EnrichmentData(startTime, endTime, enforcementName, priority, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnrichmentData)) {
            return false;
        }
        EnrichmentData enrichmentData = (EnrichmentData) other;
        return this.startTime == enrichmentData.startTime && this.endTime == enrichmentData.endTime && Intrinsics.areEqual(this.enforcementName, enrichmentData.enforcementName) && this.priority == enrichmentData.priority && Intrinsics.areEqual(this.metadata, enrichmentData.metadata);
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getEnforcementName() {
        return this.enforcementName;
    }

    public final JsonObject getMetadata() {
        return this.metadata;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.priority, c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(Long.hashCode(this.startTime) * 31, 31, this.endTime), 31, this.enforcementName), 31);
        JsonObject jsonObject = this.metadata;
        return iM + (jsonObject == null ? 0 : jsonObject.hashCode());
    }

    public String toString() {
        long j2 = this.startTime;
        long j3 = this.endTime;
        String str = this.enforcementName;
        int i2 = this.priority;
        JsonObject jsonObject = this.metadata;
        StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j2, "EnrichmentData(startTime=", ", endTime=");
        CLElement$$ExternalSyntheticOutline0.m(j3, ", enforcementName=", str, sbM);
        sbM.append(", priority=");
        sbM.append(i2);
        sbM.append(", metadata=");
        sbM.append(jsonObject);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
