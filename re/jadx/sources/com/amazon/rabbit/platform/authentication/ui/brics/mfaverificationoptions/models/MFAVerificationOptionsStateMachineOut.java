package com.amazon.rabbit.platform.authentication.ui.brics.mfaverificationoptions.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MFAVerificationOptionsStateMachineOut.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/mfaverificationoptions/models/MFAVerificationOptionsStateMachineOut;", "", "mfaType", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;", "mfaHint", "", "<init>", "(Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;Ljava/lang/String;)V", "getMfaType", "()Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;", "getMfaHint", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MFAVerificationOptionsStateMachineOut {
    private final String mfaHint;
    private final Authenticator.MFAType mfaType;

    public MFAVerificationOptionsStateMachineOut(Authenticator.MFAType mfaType, String mfaHint) {
        Intrinsics.checkNotNullParameter(mfaType, "mfaType");
        Intrinsics.checkNotNullParameter(mfaHint, "mfaHint");
        this.mfaType = mfaType;
        this.mfaHint = mfaHint;
    }

    public static /* synthetic */ MFAVerificationOptionsStateMachineOut copy$default(MFAVerificationOptionsStateMachineOut mFAVerificationOptionsStateMachineOut, Authenticator.MFAType mFAType, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mFAType = mFAVerificationOptionsStateMachineOut.mfaType;
        }
        if ((i2 & 2) != 0) {
            str = mFAVerificationOptionsStateMachineOut.mfaHint;
        }
        return mFAVerificationOptionsStateMachineOut.copy(mFAType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Authenticator.MFAType getMfaType() {
        return this.mfaType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMfaHint() {
        return this.mfaHint;
    }

    public final MFAVerificationOptionsStateMachineOut copy(Authenticator.MFAType mfaType, String mfaHint) {
        Intrinsics.checkNotNullParameter(mfaType, "mfaType");
        Intrinsics.checkNotNullParameter(mfaHint, "mfaHint");
        return new MFAVerificationOptionsStateMachineOut(mfaType, mfaHint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MFAVerificationOptionsStateMachineOut)) {
            return false;
        }
        MFAVerificationOptionsStateMachineOut mFAVerificationOptionsStateMachineOut = (MFAVerificationOptionsStateMachineOut) other;
        return this.mfaType == mFAVerificationOptionsStateMachineOut.mfaType && Intrinsics.areEqual(this.mfaHint, mFAVerificationOptionsStateMachineOut.mfaHint);
    }

    public final String getMfaHint() {
        return this.mfaHint;
    }

    public final Authenticator.MFAType getMfaType() {
        return this.mfaType;
    }

    public int hashCode() {
        return this.mfaHint.hashCode() + (this.mfaType.hashCode() * 31);
    }

    public String toString() {
        return "MFAVerificationOptionsStateMachineOut(mfaType=" + this.mfaType + ", mfaHint=" + this.mfaHint + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
