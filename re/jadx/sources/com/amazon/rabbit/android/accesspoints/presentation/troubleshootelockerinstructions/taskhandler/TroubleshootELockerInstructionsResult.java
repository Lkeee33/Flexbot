package com.amazon.rabbit.android.accesspoints.presentation.troubleshootelockerinstructions.taskhandler;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TroubleshootELockerInstructionsTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/troubleshootelockerinstructions/taskhandler/TroubleshootELockerInstructionsResult;", "", "retryAttempts", "", "status", "Lcom/amazon/rabbit/android/accesspoints/presentation/troubleshootelockerinstructions/taskhandler/TroubleshootELockerStatus;", "<init>", "(ILcom/amazon/rabbit/android/accesspoints/presentation/troubleshootelockerinstructions/taskhandler/TroubleshootELockerStatus;)V", "getRetryAttempts", "()I", "getStatus", "()Lcom/amazon/rabbit/android/accesspoints/presentation/troubleshootelockerinstructions/taskhandler/TroubleshootELockerStatus;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TroubleshootELockerInstructionsResult {
    private final int retryAttempts;
    private final TroubleshootELockerStatus status;

    public TroubleshootELockerInstructionsResult(int i2, TroubleshootELockerStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.retryAttempts = i2;
        this.status = status;
    }

    public static /* synthetic */ TroubleshootELockerInstructionsResult copy$default(TroubleshootELockerInstructionsResult troubleshootELockerInstructionsResult, int i2, TroubleshootELockerStatus troubleshootELockerStatus, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = troubleshootELockerInstructionsResult.retryAttempts;
        }
        if ((i3 & 2) != 0) {
            troubleshootELockerStatus = troubleshootELockerInstructionsResult.status;
        }
        return troubleshootELockerInstructionsResult.copy(i2, troubleshootELockerStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRetryAttempts() {
        return this.retryAttempts;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TroubleshootELockerStatus getStatus() {
        return this.status;
    }

    public final TroubleshootELockerInstructionsResult copy(int retryAttempts, TroubleshootELockerStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new TroubleshootELockerInstructionsResult(retryAttempts, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TroubleshootELockerInstructionsResult)) {
            return false;
        }
        TroubleshootELockerInstructionsResult troubleshootELockerInstructionsResult = (TroubleshootELockerInstructionsResult) other;
        return this.retryAttempts == troubleshootELockerInstructionsResult.retryAttempts && this.status == troubleshootELockerInstructionsResult.status;
    }

    public final int getRetryAttempts() {
        return this.retryAttempts;
    }

    public final TroubleshootELockerStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.status.hashCode() + (Integer.hashCode(this.retryAttempts) * 31);
    }

    public String toString() {
        return "TroubleshootELockerInstructionsResult(retryAttempts=" + this.retryAttempts + ", status=" + this.status + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
