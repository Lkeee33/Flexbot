package com.amazon.rabbit.android.accesspoints.business.elockers.exitsession;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExitELockerSessionContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/exitsession/ExitELockerSessionResult;", "", "status", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/exitsession/ExitELockerSessionStatus;", "reason", "", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/business/elockers/exitsession/ExitELockerSessionStatus;Ljava/lang/String;)V", "getStatus", "()Lcom/amazon/rabbit/android/accesspoints/business/elockers/exitsession/ExitELockerSessionStatus;", "getReason", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExitELockerSessionResult {
    private final String reason;
    private final ExitELockerSessionStatus status;

    public ExitELockerSessionResult(ExitELockerSessionStatus status, String str) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.reason = str;
    }

    public /* synthetic */ ExitELockerSessionResult(ExitELockerSessionStatus exitELockerSessionStatus, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(exitELockerSessionStatus, (i2 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ ExitELockerSessionResult copy$default(ExitELockerSessionResult exitELockerSessionResult, ExitELockerSessionStatus exitELockerSessionStatus, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            exitELockerSessionStatus = exitELockerSessionResult.status;
        }
        if ((i2 & 2) != 0) {
            str = exitELockerSessionResult.reason;
        }
        return exitELockerSessionResult.copy(exitELockerSessionStatus, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExitELockerSessionStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public final ExitELockerSessionResult copy(ExitELockerSessionStatus status, String reason) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new ExitELockerSessionResult(status, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExitELockerSessionResult)) {
            return false;
        }
        ExitELockerSessionResult exitELockerSessionResult = (ExitELockerSessionResult) other;
        return this.status == exitELockerSessionResult.status && Intrinsics.areEqual(this.reason, exitELockerSessionResult.reason);
    }

    public final String getReason() {
        return this.reason;
    }

    public final ExitELockerSessionStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        String str = this.reason;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ExitELockerSessionResult(status=" + this.status + ", reason=" + this.reason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
