package com.amazon.flex.rabbit.sentinel.statemachine.states.selfieReview.bric;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfieReviewContract.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewContract;", "", "screenTitle", "", "confirmationHeader", "retakeButtonTitle", "submitButtonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenTitle", "()Ljava/lang/String;", "setScreenTitle", "(Ljava/lang/String;)V", "getConfirmationHeader", "setConfirmationHeader", "getRetakeButtonTitle", "setRetakeButtonTitle", "getSubmitButtonTitle", "setSubmitButtonTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelfieReviewContract {
    public static final int $stable = 8;
    private String confirmationHeader;
    private String retakeButtonTitle;
    private String screenTitle;
    private String submitButtonTitle;

    public SelfieReviewContract(String screenTitle, String confirmationHeader, String retakeButtonTitle, String submitButtonTitle) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(confirmationHeader, "confirmationHeader");
        Intrinsics.checkNotNullParameter(retakeButtonTitle, "retakeButtonTitle");
        Intrinsics.checkNotNullParameter(submitButtonTitle, "submitButtonTitle");
        this.screenTitle = screenTitle;
        this.confirmationHeader = confirmationHeader;
        this.retakeButtonTitle = retakeButtonTitle;
        this.submitButtonTitle = submitButtonTitle;
    }

    public static /* synthetic */ SelfieReviewContract copy$default(SelfieReviewContract selfieReviewContract, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = selfieReviewContract.screenTitle;
        }
        if ((i2 & 2) != 0) {
            str2 = selfieReviewContract.confirmationHeader;
        }
        if ((i2 & 4) != 0) {
            str3 = selfieReviewContract.retakeButtonTitle;
        }
        if ((i2 & 8) != 0) {
            str4 = selfieReviewContract.submitButtonTitle;
        }
        return selfieReviewContract.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfirmationHeader() {
        return this.confirmationHeader;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRetakeButtonTitle() {
        return this.retakeButtonTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubmitButtonTitle() {
        return this.submitButtonTitle;
    }

    public final SelfieReviewContract copy(String screenTitle, String confirmationHeader, String retakeButtonTitle, String submitButtonTitle) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(confirmationHeader, "confirmationHeader");
        Intrinsics.checkNotNullParameter(retakeButtonTitle, "retakeButtonTitle");
        Intrinsics.checkNotNullParameter(submitButtonTitle, "submitButtonTitle");
        return new SelfieReviewContract(screenTitle, confirmationHeader, retakeButtonTitle, submitButtonTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfieReviewContract)) {
            return false;
        }
        SelfieReviewContract selfieReviewContract = (SelfieReviewContract) other;
        return Intrinsics.areEqual(this.screenTitle, selfieReviewContract.screenTitle) && Intrinsics.areEqual(this.confirmationHeader, selfieReviewContract.confirmationHeader) && Intrinsics.areEqual(this.retakeButtonTitle, selfieReviewContract.retakeButtonTitle) && Intrinsics.areEqual(this.submitButtonTitle, selfieReviewContract.submitButtonTitle);
    }

    public final String getConfirmationHeader() {
        return this.confirmationHeader;
    }

    public final String getRetakeButtonTitle() {
        return this.retakeButtonTitle;
    }

    public final String getScreenTitle() {
        return this.screenTitle;
    }

    public final String getSubmitButtonTitle() {
        return this.submitButtonTitle;
    }

    public int hashCode() {
        return this.submitButtonTitle.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.screenTitle.hashCode() * 31, 31, this.confirmationHeader), 31, this.retakeButtonTitle);
    }

    public final void setConfirmationHeader(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.confirmationHeader = str;
    }

    public final void setRetakeButtonTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.retakeButtonTitle = str;
    }

    public final void setScreenTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenTitle = str;
    }

    public final void setSubmitButtonTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.submitButtonTitle = str;
    }

    public String toString() {
        String str = this.screenTitle;
        String str2 = this.confirmationHeader;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("SelfieReviewContract(screenTitle=", str, ", confirmationHeader=", str2, ", retakeButtonTitle="), this.retakeButtonTitle, ", submitButtonTitle=", this.submitButtonTitle, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
