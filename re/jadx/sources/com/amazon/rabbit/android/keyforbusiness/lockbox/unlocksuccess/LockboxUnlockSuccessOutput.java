package com.amazon.rabbit.android.keyforbusiness.lockbox.unlocksuccess;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.keyforbusiness.lockbox.unlockprompt.LockboxUnlockPromptContract;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockboxUnlockSuccessContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlocksuccess/LockboxUnlockSuccessOutput;", "", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/LockboxUnlockPromptContract$IngressPoint;", "nextStep", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlocksuccess/LockboxUnlockSuccessOutput$NextStep;", "<init>", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/LockboxUnlockPromptContract$IngressPoint;Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlocksuccess/LockboxUnlockSuccessOutput$NextStep;)V", "getIngressPoint", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/LockboxUnlockPromptContract$IngressPoint;", "getNextStep", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlocksuccess/LockboxUnlockSuccessOutput$NextStep;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "NextStep", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockboxUnlockSuccessOutput {
    public static final int $stable = 0;
    private final LockboxUnlockPromptContract.IngressPoint ingressPoint;
    private final NextStep nextStep;

    /* JADX INFO: compiled from: LockboxUnlockSuccessContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlocksuccess/LockboxUnlockSuccessOutput$NextStep;", "", "<init>", "(Ljava/lang/String;I)V", "SCAN_PACKAGES", "RETURN_KEY", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum NextStep {
        SCAN_PACKAGES,
        RETURN_KEY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<NextStep> getEntries() {
            return $ENTRIES;
        }
    }

    public LockboxUnlockSuccessOutput(LockboxUnlockPromptContract.IngressPoint ingressPoint, NextStep nextStep) {
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        this.ingressPoint = ingressPoint;
        this.nextStep = nextStep;
    }

    public static /* synthetic */ LockboxUnlockSuccessOutput copy$default(LockboxUnlockSuccessOutput lockboxUnlockSuccessOutput, LockboxUnlockPromptContract.IngressPoint ingressPoint, NextStep nextStep, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            ingressPoint = lockboxUnlockSuccessOutput.ingressPoint;
        }
        if ((i2 & 2) != 0) {
            nextStep = lockboxUnlockSuccessOutput.nextStep;
        }
        return lockboxUnlockSuccessOutput.copy(ingressPoint, nextStep);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LockboxUnlockPromptContract.IngressPoint getIngressPoint() {
        return this.ingressPoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NextStep getNextStep() {
        return this.nextStep;
    }

    public final LockboxUnlockSuccessOutput copy(LockboxUnlockPromptContract.IngressPoint ingressPoint, NextStep nextStep) {
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        return new LockboxUnlockSuccessOutput(ingressPoint, nextStep);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockboxUnlockSuccessOutput)) {
            return false;
        }
        LockboxUnlockSuccessOutput lockboxUnlockSuccessOutput = (LockboxUnlockSuccessOutput) other;
        return this.ingressPoint == lockboxUnlockSuccessOutput.ingressPoint && this.nextStep == lockboxUnlockSuccessOutput.nextStep;
    }

    public final LockboxUnlockPromptContract.IngressPoint getIngressPoint() {
        return this.ingressPoint;
    }

    public final NextStep getNextStep() {
        return this.nextStep;
    }

    public int hashCode() {
        return this.nextStep.hashCode() + (this.ingressPoint.hashCode() * 31);
    }

    public String toString() {
        return "LockboxUnlockSuccessOutput(ingressPoint=" + this.ingressPoint + ", nextStep=" + this.nextStep + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
