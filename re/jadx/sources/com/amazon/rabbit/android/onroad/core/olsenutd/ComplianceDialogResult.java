package com.amazon.rabbit.android.onroad.core.olsenutd;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComplianceDialogResult.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/olsenutd/ComplianceDialogResult;", "", "dialogType", "Lcom/amazon/rabbit/android/onroad/core/olsenutd/UTDComplianceDialogType;", "timerStartTimestamp", "", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/olsenutd/UTDComplianceDialogType;J)V", "getDialogType", "()Lcom/amazon/rabbit/android/onroad/core/olsenutd/UTDComplianceDialogType;", "getTimerStartTimestamp", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ComplianceDialogResult {
    private final UTDComplianceDialogType dialogType;
    private final long timerStartTimestamp;

    public ComplianceDialogResult(UTDComplianceDialogType dialogType, long j2) {
        Intrinsics.checkNotNullParameter(dialogType, "dialogType");
        this.dialogType = dialogType;
        this.timerStartTimestamp = j2;
    }

    public /* synthetic */ ComplianceDialogResult(UTDComplianceDialogType uTDComplianceDialogType, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(uTDComplianceDialogType, (i2 & 2) != 0 ? 0L : j2);
    }

    public static /* synthetic */ ComplianceDialogResult copy$default(ComplianceDialogResult complianceDialogResult, UTDComplianceDialogType uTDComplianceDialogType, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            uTDComplianceDialogType = complianceDialogResult.dialogType;
        }
        if ((i2 & 2) != 0) {
            j2 = complianceDialogResult.timerStartTimestamp;
        }
        return complianceDialogResult.copy(uTDComplianceDialogType, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UTDComplianceDialogType getDialogType() {
        return this.dialogType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimerStartTimestamp() {
        return this.timerStartTimestamp;
    }

    public final ComplianceDialogResult copy(UTDComplianceDialogType dialogType, long timerStartTimestamp) {
        Intrinsics.checkNotNullParameter(dialogType, "dialogType");
        return new ComplianceDialogResult(dialogType, timerStartTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComplianceDialogResult)) {
            return false;
        }
        ComplianceDialogResult complianceDialogResult = (ComplianceDialogResult) other;
        return this.dialogType == complianceDialogResult.dialogType && this.timerStartTimestamp == complianceDialogResult.timerStartTimestamp;
    }

    public final UTDComplianceDialogType getDialogType() {
        return this.dialogType;
    }

    public final long getTimerStartTimestamp() {
        return this.timerStartTimestamp;
    }

    public int hashCode() {
        return Long.hashCode(this.timerStartTimestamp) + (this.dialogType.hashCode() * 31);
    }

    public String toString() {
        return "ComplianceDialogResult(dialogType=" + this.dialogType + ", timerStartTimestamp=" + this.timerStartTimestamp + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
