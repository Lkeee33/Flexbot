package com.amazon.rabbitkirchhoff.locationcadence;

import a.F$$ExternalSyntheticOutline2;
import a.c$$ExternalSyntheticOutline0;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationCadenceStore.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbitkirchhoff/locationcadence/BoostState;", "", LocationCadenceMessageParser.KEY_EXPIRES_AT, "", LocationCadenceMessageParser.KEY_COMMAND_ID, "", "lastSeenIssuedAt", "<init>", "(JLjava/lang/String;J)V", "getExpiresAtEpochMs", "()J", "getCommandId", "()Ljava/lang/String;", "getLastSeenIssuedAt", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BoostState {
    private final String commandId;
    private final long expiresAtEpochMs;
    private final long lastSeenIssuedAt;

    public BoostState(long j2, String commandId, long j3) {
        Intrinsics.checkNotNullParameter(commandId, "commandId");
        this.expiresAtEpochMs = j2;
        this.commandId = commandId;
        this.lastSeenIssuedAt = j3;
    }

    public static /* synthetic */ BoostState copy$default(BoostState boostState, long j2, String str, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = boostState.expiresAtEpochMs;
        }
        long j4 = j2;
        if ((i2 & 2) != 0) {
            str = boostState.commandId;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            j3 = boostState.lastSeenIssuedAt;
        }
        return boostState.copy(j4, str2, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getExpiresAtEpochMs() {
        return this.expiresAtEpochMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCommandId() {
        return this.commandId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getLastSeenIssuedAt() {
        return this.lastSeenIssuedAt;
    }

    public final BoostState copy(long expiresAtEpochMs, String commandId, long lastSeenIssuedAt) {
        Intrinsics.checkNotNullParameter(commandId, "commandId");
        return new BoostState(expiresAtEpochMs, commandId, lastSeenIssuedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoostState)) {
            return false;
        }
        BoostState boostState = (BoostState) other;
        return this.expiresAtEpochMs == boostState.expiresAtEpochMs && Intrinsics.areEqual(this.commandId, boostState.commandId) && this.lastSeenIssuedAt == boostState.lastSeenIssuedAt;
    }

    public final String getCommandId() {
        return this.commandId;
    }

    public final long getExpiresAtEpochMs() {
        return this.expiresAtEpochMs;
    }

    public final long getLastSeenIssuedAt() {
        return this.lastSeenIssuedAt;
    }

    public int hashCode() {
        return Long.hashCode(this.lastSeenIssuedAt) + c$$ExternalSyntheticOutline0.m(Long.hashCode(this.expiresAtEpochMs) * 31, 31, this.commandId);
    }

    public String toString() {
        return F$$ExternalSyntheticOutline2.m(this.lastSeenIssuedAt, ", lastSeenIssuedAt=", CrashDetailKeys.CLOSED_PARENTHESIS, MuxerUtil$$ExternalSyntheticOutline0.m(this.expiresAtEpochMs, "BoostState(expiresAtEpochMs=", ", commandId=", this.commandId));
    }
}
