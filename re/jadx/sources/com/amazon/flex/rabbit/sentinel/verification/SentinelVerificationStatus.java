package com.amazon.flex.rabbit.sentinel.verification;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.Checkpoint;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SentinelVerificationStatus.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/verification/SentinelVerificationStatus;", "", "checkpoint", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/Checkpoint;", "verificationRequired", "", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/Checkpoint;Z)V", "getCheckpoint", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/Checkpoint;", "getVerificationRequired", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SentinelVerificationStatus {
    public static final int $stable = 0;
    private final Checkpoint checkpoint;
    private final boolean verificationRequired;

    public SentinelVerificationStatus(Checkpoint checkpoint, boolean z2) {
        Intrinsics.checkNotNullParameter(checkpoint, "checkpoint");
        this.checkpoint = checkpoint;
        this.verificationRequired = z2;
    }

    public static /* synthetic */ SentinelVerificationStatus copy$default(SentinelVerificationStatus sentinelVerificationStatus, Checkpoint checkpoint, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            checkpoint = sentinelVerificationStatus.checkpoint;
        }
        if ((i2 & 2) != 0) {
            z2 = sentinelVerificationStatus.verificationRequired;
        }
        return sentinelVerificationStatus.copy(checkpoint, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Checkpoint getCheckpoint() {
        return this.checkpoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getVerificationRequired() {
        return this.verificationRequired;
    }

    public final SentinelVerificationStatus copy(Checkpoint checkpoint, boolean verificationRequired) {
        Intrinsics.checkNotNullParameter(checkpoint, "checkpoint");
        return new SentinelVerificationStatus(checkpoint, verificationRequired);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SentinelVerificationStatus)) {
            return false;
        }
        SentinelVerificationStatus sentinelVerificationStatus = (SentinelVerificationStatus) other;
        return this.checkpoint == sentinelVerificationStatus.checkpoint && this.verificationRequired == sentinelVerificationStatus.verificationRequired;
    }

    public final Checkpoint getCheckpoint() {
        return this.checkpoint;
    }

    public final boolean getVerificationRequired() {
        return this.verificationRequired;
    }

    public int hashCode() {
        return Boolean.hashCode(this.verificationRequired) + (this.checkpoint.hashCode() * 31);
    }

    public String toString() {
        return "SentinelVerificationStatus(checkpoint=" + this.checkpoint + ", verificationRequired=" + this.verificationRequired + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
