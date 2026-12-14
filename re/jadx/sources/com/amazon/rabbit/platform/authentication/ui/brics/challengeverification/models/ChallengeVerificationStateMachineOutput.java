package com.amazon.rabbit.platform.authentication.ui.brics.challengeverification.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChallengeVerificationStateMachineOutput.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/models/ChallengeVerificationStateMachineOutput;", "", "accountVerified", "", "<init>", "(Z)V", "getAccountVerified", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChallengeVerificationStateMachineOutput {
    private final boolean accountVerified;

    public ChallengeVerificationStateMachineOutput(boolean z2) {
        this.accountVerified = z2;
    }

    public static /* synthetic */ ChallengeVerificationStateMachineOutput copy$default(ChallengeVerificationStateMachineOutput challengeVerificationStateMachineOutput, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = challengeVerificationStateMachineOutput.accountVerified;
        }
        return challengeVerificationStateMachineOutput.copy(z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAccountVerified() {
        return this.accountVerified;
    }

    public final ChallengeVerificationStateMachineOutput copy(boolean accountVerified) {
        return new ChallengeVerificationStateMachineOutput(accountVerified);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ChallengeVerificationStateMachineOutput) && this.accountVerified == ((ChallengeVerificationStateMachineOutput) other).accountVerified;
    }

    public final boolean getAccountVerified() {
        return this.accountVerified;
    }

    public int hashCode() {
        return Boolean.hashCode(this.accountVerified);
    }

    public String toString() {
        return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("ChallengeVerificationStateMachineOutput(accountVerified=", CrashDetailKeys.CLOSED_PARENTHESIS, this.accountVerified);
    }
}
