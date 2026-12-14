package com.amazon.flex.rabbit.sentinel.statemachine.states.santiyCheckFailure.bric;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SanityCheckFailureContract.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/santiyCheckFailure/bric/SanityCheckFailureContract;", "", "failedSanityChecksMessage", "", "retakeButtonTitle", "screenTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFailedSanityChecksMessage", "()Ljava/lang/String;", "setFailedSanityChecksMessage", "(Ljava/lang/String;)V", "getRetakeButtonTitle", "setRetakeButtonTitle", "getScreenTitle", "setScreenTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SanityCheckFailureContract {
    public static final int $stable = 8;
    private String failedSanityChecksMessage;
    private String retakeButtonTitle;
    private String screenTitle;

    public SanityCheckFailureContract(String failedSanityChecksMessage, String retakeButtonTitle, String screenTitle) {
        Intrinsics.checkNotNullParameter(failedSanityChecksMessage, "failedSanityChecksMessage");
        Intrinsics.checkNotNullParameter(retakeButtonTitle, "retakeButtonTitle");
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        this.failedSanityChecksMessage = failedSanityChecksMessage;
        this.retakeButtonTitle = retakeButtonTitle;
        this.screenTitle = screenTitle;
    }

    public static /* synthetic */ SanityCheckFailureContract copy$default(SanityCheckFailureContract sanityCheckFailureContract, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sanityCheckFailureContract.failedSanityChecksMessage;
        }
        if ((i2 & 2) != 0) {
            str2 = sanityCheckFailureContract.retakeButtonTitle;
        }
        if ((i2 & 4) != 0) {
            str3 = sanityCheckFailureContract.screenTitle;
        }
        return sanityCheckFailureContract.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFailedSanityChecksMessage() {
        return this.failedSanityChecksMessage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRetakeButtonTitle() {
        return this.retakeButtonTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    public final SanityCheckFailureContract copy(String failedSanityChecksMessage, String retakeButtonTitle, String screenTitle) {
        Intrinsics.checkNotNullParameter(failedSanityChecksMessage, "failedSanityChecksMessage");
        Intrinsics.checkNotNullParameter(retakeButtonTitle, "retakeButtonTitle");
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        return new SanityCheckFailureContract(failedSanityChecksMessage, retakeButtonTitle, screenTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SanityCheckFailureContract)) {
            return false;
        }
        SanityCheckFailureContract sanityCheckFailureContract = (SanityCheckFailureContract) other;
        return Intrinsics.areEqual(this.failedSanityChecksMessage, sanityCheckFailureContract.failedSanityChecksMessage) && Intrinsics.areEqual(this.retakeButtonTitle, sanityCheckFailureContract.retakeButtonTitle) && Intrinsics.areEqual(this.screenTitle, sanityCheckFailureContract.screenTitle);
    }

    public final String getFailedSanityChecksMessage() {
        return this.failedSanityChecksMessage;
    }

    public final String getRetakeButtonTitle() {
        return this.retakeButtonTitle;
    }

    public final String getScreenTitle() {
        return this.screenTitle;
    }

    public int hashCode() {
        return this.screenTitle.hashCode() + c$$ExternalSyntheticOutline0.m(this.failedSanityChecksMessage.hashCode() * 31, 31, this.retakeButtonTitle);
    }

    public final void setFailedSanityChecksMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.failedSanityChecksMessage = str;
    }

    public final void setRetakeButtonTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.retakeButtonTitle = str;
    }

    public final void setScreenTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenTitle = str;
    }

    public String toString() {
        String str = this.failedSanityChecksMessage;
        String str2 = this.retakeButtonTitle;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("SanityCheckFailureContract(failedSanityChecksMessage=", str, ", retakeButtonTitle=", str2, ", screenTitle="), this.screenTitle, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
