package com.amazon.rabbit.platform.authentication.ui.brics.challengeverification.models;

import a.G$$ExternalSyntheticOutline0;
import androidx.autofill.HintConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChallengeVerificationContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/models/ChallengeVerificationContract;", "", HintConstants.AUTOFILL_HINT_USERNAME, "", "mfaType", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;", "mfaHint", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;Ljava/lang/String;)V", "getUsername", "()Ljava/lang/String;", "getMfaType", "()Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;", "getMfaHint", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChallengeVerificationContract {
    private final String mfaHint;
    private final Authenticator.MFAType mfaType;
    private final String username;

    public ChallengeVerificationContract(String username, Authenticator.MFAType mfaType, String mfaHint) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(mfaType, "mfaType");
        Intrinsics.checkNotNullParameter(mfaHint, "mfaHint");
        this.username = username;
        this.mfaType = mfaType;
        this.mfaHint = mfaHint;
    }

    public static /* synthetic */ ChallengeVerificationContract copy$default(ChallengeVerificationContract challengeVerificationContract, String str, Authenticator.MFAType mFAType, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = challengeVerificationContract.username;
        }
        if ((i2 & 2) != 0) {
            mFAType = challengeVerificationContract.mfaType;
        }
        if ((i2 & 4) != 0) {
            str2 = challengeVerificationContract.mfaHint;
        }
        return challengeVerificationContract.copy(str, mFAType, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Authenticator.MFAType getMfaType() {
        return this.mfaType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMfaHint() {
        return this.mfaHint;
    }

    public final ChallengeVerificationContract copy(String username, Authenticator.MFAType mfaType, String mfaHint) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(mfaType, "mfaType");
        Intrinsics.checkNotNullParameter(mfaHint, "mfaHint");
        return new ChallengeVerificationContract(username, mfaType, mfaHint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChallengeVerificationContract)) {
            return false;
        }
        ChallengeVerificationContract challengeVerificationContract = (ChallengeVerificationContract) other;
        return Intrinsics.areEqual(this.username, challengeVerificationContract.username) && this.mfaType == challengeVerificationContract.mfaType && Intrinsics.areEqual(this.mfaHint, challengeVerificationContract.mfaHint);
    }

    public final String getMfaHint() {
        return this.mfaHint;
    }

    public final Authenticator.MFAType getMfaType() {
        return this.mfaType;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return this.mfaHint.hashCode() + ((this.mfaType.hashCode() + (this.username.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.username;
        Authenticator.MFAType mFAType = this.mfaType;
        String str2 = this.mfaHint;
        StringBuilder sb = new StringBuilder("ChallengeVerificationContract(username=");
        sb.append(str);
        sb.append(", mfaType=");
        sb.append(mFAType);
        sb.append(", mfaHint=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
