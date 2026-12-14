package com.amazon.rabbit.doorstepservices.tasks;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetFeatureFlagsTask.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/tasks/GetFeatureFlagsOutput;", "", "improveDoorStepTransparencyFeatureFlag", "Lcom/amazon/rabbit/doorstepservices/tasks/ImproveDoorStepTransparencyFeatureFlag;", "exchangeDelinkingFeatureFlags", "Lcom/amazon/rabbit/doorstepservices/tasks/ExchangeDelinkingFeatureFlags;", "preventReattemptItemVerificationFeatureFlags", "Lcom/amazon/rabbit/doorstepservices/tasks/PreventReattemptItemVerificationFeatureFlags;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/tasks/ImproveDoorStepTransparencyFeatureFlag;Lcom/amazon/rabbit/doorstepservices/tasks/ExchangeDelinkingFeatureFlags;Lcom/amazon/rabbit/doorstepservices/tasks/PreventReattemptItemVerificationFeatureFlags;)V", "getImproveDoorStepTransparencyFeatureFlag", "()Lcom/amazon/rabbit/doorstepservices/tasks/ImproveDoorStepTransparencyFeatureFlag;", "getExchangeDelinkingFeatureFlags", "()Lcom/amazon/rabbit/doorstepservices/tasks/ExchangeDelinkingFeatureFlags;", "getPreventReattemptItemVerificationFeatureFlags", "()Lcom/amazon/rabbit/doorstepservices/tasks/PreventReattemptItemVerificationFeatureFlags;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetFeatureFlagsOutput {
    private final ExchangeDelinkingFeatureFlags exchangeDelinkingFeatureFlags;
    private final ImproveDoorStepTransparencyFeatureFlag improveDoorStepTransparencyFeatureFlag;
    private final PreventReattemptItemVerificationFeatureFlags preventReattemptItemVerificationFeatureFlags;

    public GetFeatureFlagsOutput(ImproveDoorStepTransparencyFeatureFlag improveDoorStepTransparencyFeatureFlag, ExchangeDelinkingFeatureFlags exchangeDelinkingFeatureFlags, PreventReattemptItemVerificationFeatureFlags preventReattemptItemVerificationFeatureFlags) {
        Intrinsics.checkNotNullParameter(improveDoorStepTransparencyFeatureFlag, "improveDoorStepTransparencyFeatureFlag");
        Intrinsics.checkNotNullParameter(exchangeDelinkingFeatureFlags, "exchangeDelinkingFeatureFlags");
        Intrinsics.checkNotNullParameter(preventReattemptItemVerificationFeatureFlags, "preventReattemptItemVerificationFeatureFlags");
        this.improveDoorStepTransparencyFeatureFlag = improveDoorStepTransparencyFeatureFlag;
        this.exchangeDelinkingFeatureFlags = exchangeDelinkingFeatureFlags;
        this.preventReattemptItemVerificationFeatureFlags = preventReattemptItemVerificationFeatureFlags;
    }

    public static /* synthetic */ GetFeatureFlagsOutput copy$default(GetFeatureFlagsOutput getFeatureFlagsOutput, ImproveDoorStepTransparencyFeatureFlag improveDoorStepTransparencyFeatureFlag, ExchangeDelinkingFeatureFlags exchangeDelinkingFeatureFlags, PreventReattemptItemVerificationFeatureFlags preventReattemptItemVerificationFeatureFlags, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            improveDoorStepTransparencyFeatureFlag = getFeatureFlagsOutput.improveDoorStepTransparencyFeatureFlag;
        }
        if ((i2 & 2) != 0) {
            exchangeDelinkingFeatureFlags = getFeatureFlagsOutput.exchangeDelinkingFeatureFlags;
        }
        if ((i2 & 4) != 0) {
            preventReattemptItemVerificationFeatureFlags = getFeatureFlagsOutput.preventReattemptItemVerificationFeatureFlags;
        }
        return getFeatureFlagsOutput.copy(improveDoorStepTransparencyFeatureFlag, exchangeDelinkingFeatureFlags, preventReattemptItemVerificationFeatureFlags);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ImproveDoorStepTransparencyFeatureFlag getImproveDoorStepTransparencyFeatureFlag() {
        return this.improveDoorStepTransparencyFeatureFlag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ExchangeDelinkingFeatureFlags getExchangeDelinkingFeatureFlags() {
        return this.exchangeDelinkingFeatureFlags;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PreventReattemptItemVerificationFeatureFlags getPreventReattemptItemVerificationFeatureFlags() {
        return this.preventReattemptItemVerificationFeatureFlags;
    }

    public final GetFeatureFlagsOutput copy(ImproveDoorStepTransparencyFeatureFlag improveDoorStepTransparencyFeatureFlag, ExchangeDelinkingFeatureFlags exchangeDelinkingFeatureFlags, PreventReattemptItemVerificationFeatureFlags preventReattemptItemVerificationFeatureFlags) {
        Intrinsics.checkNotNullParameter(improveDoorStepTransparencyFeatureFlag, "improveDoorStepTransparencyFeatureFlag");
        Intrinsics.checkNotNullParameter(exchangeDelinkingFeatureFlags, "exchangeDelinkingFeatureFlags");
        Intrinsics.checkNotNullParameter(preventReattemptItemVerificationFeatureFlags, "preventReattemptItemVerificationFeatureFlags");
        return new GetFeatureFlagsOutput(improveDoorStepTransparencyFeatureFlag, exchangeDelinkingFeatureFlags, preventReattemptItemVerificationFeatureFlags);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetFeatureFlagsOutput)) {
            return false;
        }
        GetFeatureFlagsOutput getFeatureFlagsOutput = (GetFeatureFlagsOutput) other;
        return Intrinsics.areEqual(this.improveDoorStepTransparencyFeatureFlag, getFeatureFlagsOutput.improveDoorStepTransparencyFeatureFlag) && Intrinsics.areEqual(this.exchangeDelinkingFeatureFlags, getFeatureFlagsOutput.exchangeDelinkingFeatureFlags) && Intrinsics.areEqual(this.preventReattemptItemVerificationFeatureFlags, getFeatureFlagsOutput.preventReattemptItemVerificationFeatureFlags);
    }

    public final ExchangeDelinkingFeatureFlags getExchangeDelinkingFeatureFlags() {
        return this.exchangeDelinkingFeatureFlags;
    }

    public final ImproveDoorStepTransparencyFeatureFlag getImproveDoorStepTransparencyFeatureFlag() {
        return this.improveDoorStepTransparencyFeatureFlag;
    }

    public final PreventReattemptItemVerificationFeatureFlags getPreventReattemptItemVerificationFeatureFlags() {
        return this.preventReattemptItemVerificationFeatureFlags;
    }

    public int hashCode() {
        return this.preventReattemptItemVerificationFeatureFlags.hashCode() + ((this.exchangeDelinkingFeatureFlags.hashCode() + (this.improveDoorStepTransparencyFeatureFlag.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "GetFeatureFlagsOutput(improveDoorStepTransparencyFeatureFlag=" + this.improveDoorStepTransparencyFeatureFlag + ", exchangeDelinkingFeatureFlags=" + this.exchangeDelinkingFeatureFlags + ", preventReattemptItemVerificationFeatureFlags=" + this.preventReattemptItemVerificationFeatureFlags + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
