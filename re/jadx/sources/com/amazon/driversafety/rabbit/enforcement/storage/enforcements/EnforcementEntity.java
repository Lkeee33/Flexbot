package com.amazon.driversafety.rabbit.enforcement.storage.enforcements;

import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnforcementEntity.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/storage/enforcements/EnforcementEntity;", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "severityLevel", "", "type", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "getTimestamp", "()J", "getSeverityLevel", "()Ljava/lang/String;", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EnforcementEntity {
    private final String severityLevel;
    private final long timestamp;
    private final String type;

    public EnforcementEntity(long j2, String str, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.timestamp = j2;
        this.severityLevel = str;
        this.type = type;
    }

    public static /* synthetic */ EnforcementEntity copy$default(EnforcementEntity enforcementEntity, long j2, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = enforcementEntity.timestamp;
        }
        if ((i2 & 2) != 0) {
            str = enforcementEntity.severityLevel;
        }
        if ((i2 & 4) != 0) {
            str2 = enforcementEntity.type;
        }
        return enforcementEntity.copy(j2, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSeverityLevel() {
        return this.severityLevel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final EnforcementEntity copy(long timestamp, String severityLevel, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new EnforcementEntity(timestamp, severityLevel, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnforcementEntity)) {
            return false;
        }
        EnforcementEntity enforcementEntity = (EnforcementEntity) other;
        return this.timestamp == enforcementEntity.timestamp && Intrinsics.areEqual(this.severityLevel, enforcementEntity.severityLevel) && Intrinsics.areEqual(this.type, enforcementEntity.type);
    }

    public final String getSeverityLevel() {
        return this.severityLevel;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.timestamp) * 31;
        String str = this.severityLevel;
        return this.type.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        long j2 = this.timestamp;
        String str = this.severityLevel;
        return MetricSchema$$ExternalSyntheticOutline1.m(MuxerUtil$$ExternalSyntheticOutline0.m(j2, "EnforcementEntity(timestamp=", ", severityLevel=", str), ", type=", this.type, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
