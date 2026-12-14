package com.amazon.rabbit.android.eventbus.event;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SyncJobFinishedEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001eB/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/eventbus/event/SyncJobFinishedEvent;", "", "syncJobResult", "Lcom/amazon/rabbit/android/eventbus/event/SyncJobFinishedEvent$SyncJobResult;", "jobInstanceId", "", "errorCode", "", "exception", "", "<init>", "(Lcom/amazon/rabbit/android/eventbus/event/SyncJobFinishedEvent$SyncJobResult;Ljava/lang/String;ILjava/lang/Throwable;)V", "getSyncJobResult", "()Lcom/amazon/rabbit/android/eventbus/event/SyncJobFinishedEvent$SyncJobResult;", "getJobInstanceId", "()Ljava/lang/String;", "getErrorCode", "()I", "getException", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "SyncJobResult", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SyncJobFinishedEvent {
    public static final int $stable = 8;
    private final int errorCode;
    private final Throwable exception;
    private final String jobInstanceId;
    private final SyncJobResult syncJobResult;

    /* JADX INFO: compiled from: SyncJobFinishedEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/eventbus/event/SyncJobFinishedEvent$SyncJobResult;", "", "<init>", "(Ljava/lang/String;I)V", "RESULT_SUCCESS", "RESULT_ERROR_NETWORK", "RESULT_ERROR_SYNC", "RESULT_CANCELLED", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum SyncJobResult {
        RESULT_SUCCESS,
        RESULT_ERROR_NETWORK,
        RESULT_ERROR_SYNC,
        RESULT_CANCELLED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<SyncJobResult> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SyncJobFinishedEvent(SyncJobResult syncJobResult, String jobInstanceId) {
        this(syncJobResult, jobInstanceId, 0, null, 12, null);
        Intrinsics.checkNotNullParameter(syncJobResult, "syncJobResult");
        Intrinsics.checkNotNullParameter(jobInstanceId, "jobInstanceId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SyncJobFinishedEvent(SyncJobResult syncJobResult, String jobInstanceId, int i2) {
        this(syncJobResult, jobInstanceId, i2, null, 8, null);
        Intrinsics.checkNotNullParameter(syncJobResult, "syncJobResult");
        Intrinsics.checkNotNullParameter(jobInstanceId, "jobInstanceId");
    }

    public SyncJobFinishedEvent(SyncJobResult syncJobResult, String jobInstanceId, int i2, Throwable th) {
        Intrinsics.checkNotNullParameter(syncJobResult, "syncJobResult");
        Intrinsics.checkNotNullParameter(jobInstanceId, "jobInstanceId");
        this.syncJobResult = syncJobResult;
        this.jobInstanceId = jobInstanceId;
        this.errorCode = i2;
        this.exception = th;
    }

    public /* synthetic */ SyncJobFinishedEvent(SyncJobResult syncJobResult, String str, int i2, Throwable th, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(syncJobResult, str, (i3 & 4) != 0 ? -1 : i2, (i3 & 8) != 0 ? null : th);
    }

    public static /* synthetic */ SyncJobFinishedEvent copy$default(SyncJobFinishedEvent syncJobFinishedEvent, SyncJobResult syncJobResult, String str, int i2, Throwable th, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            syncJobResult = syncJobFinishedEvent.syncJobResult;
        }
        if ((i3 & 2) != 0) {
            str = syncJobFinishedEvent.jobInstanceId;
        }
        if ((i3 & 4) != 0) {
            i2 = syncJobFinishedEvent.errorCode;
        }
        if ((i3 & 8) != 0) {
            th = syncJobFinishedEvent.exception;
        }
        return syncJobFinishedEvent.copy(syncJobResult, str, i2, th);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SyncJobResult getSyncJobResult() {
        return this.syncJobResult;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getJobInstanceId() {
        return this.jobInstanceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Throwable getException() {
        return this.exception;
    }

    public final SyncJobFinishedEvent copy(SyncJobResult syncJobResult, String jobInstanceId, int errorCode, Throwable exception) {
        Intrinsics.checkNotNullParameter(syncJobResult, "syncJobResult");
        Intrinsics.checkNotNullParameter(jobInstanceId, "jobInstanceId");
        return new SyncJobFinishedEvent(syncJobResult, jobInstanceId, errorCode, exception);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SyncJobFinishedEvent)) {
            return false;
        }
        SyncJobFinishedEvent syncJobFinishedEvent = (SyncJobFinishedEvent) other;
        return this.syncJobResult == syncJobFinishedEvent.syncJobResult && Intrinsics.areEqual(this.jobInstanceId, syncJobFinishedEvent.jobInstanceId) && this.errorCode == syncJobFinishedEvent.errorCode && Intrinsics.areEqual(this.exception, syncJobFinishedEvent.exception);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final Throwable getException() {
        return this.exception;
    }

    public final String getJobInstanceId() {
        return this.jobInstanceId;
    }

    public final SyncJobResult getSyncJobResult() {
        return this.syncJobResult;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.errorCode, c$$ExternalSyntheticOutline0.m(this.syncJobResult.hashCode() * 31, 31, this.jobInstanceId), 31);
        Throwable th = this.exception;
        return iM + (th == null ? 0 : th.hashCode());
    }

    public String toString() {
        return "SyncJobFinishedEvent(syncJobResult=" + this.syncJobResult + ", jobInstanceId=" + this.jobInstanceId + ", errorCode=" + this.errorCode + ", exception=" + this.exception + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
