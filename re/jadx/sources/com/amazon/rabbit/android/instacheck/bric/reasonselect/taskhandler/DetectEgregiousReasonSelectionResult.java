package com.amazon.rabbit.android.instacheck.bric.reasonselect.taskhandler;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetectEgregiousReasonSelectionTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/taskhandler/DetectEgregiousReasonSelectionResult;", "", "action", "", "reasonCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAction$RabbitAndroidInstaCheck_release", "()Ljava/lang/String;", "getReasonCode$RabbitAndroidInstaCheck_release", "component1", "component1$RabbitAndroidInstaCheck_release", "component2", "component2$RabbitAndroidInstaCheck_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DetectEgregiousReasonSelectionResult {
    private final String action;
    private final String reasonCode;

    public DetectEgregiousReasonSelectionResult(String action, String reasonCode) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        this.action = action;
        this.reasonCode = reasonCode;
    }

    public static /* synthetic */ DetectEgregiousReasonSelectionResult copy$default(DetectEgregiousReasonSelectionResult detectEgregiousReasonSelectionResult, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = detectEgregiousReasonSelectionResult.action;
        }
        if ((i2 & 2) != 0) {
            str2 = detectEgregiousReasonSelectionResult.reasonCode;
        }
        return detectEgregiousReasonSelectionResult.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidInstaCheck_release, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidInstaCheck_release, reason: from getter */
    public final String getReasonCode() {
        return this.reasonCode;
    }

    public final DetectEgregiousReasonSelectionResult copy(String action, String reasonCode) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        return new DetectEgregiousReasonSelectionResult(action, reasonCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetectEgregiousReasonSelectionResult)) {
            return false;
        }
        DetectEgregiousReasonSelectionResult detectEgregiousReasonSelectionResult = (DetectEgregiousReasonSelectionResult) other;
        return Intrinsics.areEqual(this.action, detectEgregiousReasonSelectionResult.action) && Intrinsics.areEqual(this.reasonCode, detectEgregiousReasonSelectionResult.reasonCode);
    }

    public final String getAction$RabbitAndroidInstaCheck_release() {
        return this.action;
    }

    public final String getReasonCode$RabbitAndroidInstaCheck_release() {
        return this.reasonCode;
    }

    public int hashCode() {
        return this.reasonCode.hashCode() + (this.action.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("DetectEgregiousReasonSelectionResult(action=", this.action, ", reasonCode=", this.reasonCode, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
