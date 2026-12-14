package com.amazon.rabbit.doorstepservices.tasks;

import a.F$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import kotlin.Metadata;

/* JADX INFO: compiled from: GetFeatureFlagsTask.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/tasks/ImproveDoorStepTransparencyFeatureFlag;", "", "isDoorstepCustomerChoiceSummaryEnabled", "", "maxNotificationRetryAttempts", "", "continueButtonElapsedTimeSeconds", "", "<init>", "(ZID)V", "()Z", "getMaxNotificationRetryAttempts", "()I", "getContinueButtonElapsedTimeSeconds", "()D", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ImproveDoorStepTransparencyFeatureFlag {
    private final double continueButtonElapsedTimeSeconds;
    private final boolean isDoorstepCustomerChoiceSummaryEnabled;
    private final int maxNotificationRetryAttempts;

    public ImproveDoorStepTransparencyFeatureFlag(boolean z2, int i2, double d2) {
        this.isDoorstepCustomerChoiceSummaryEnabled = z2;
        this.maxNotificationRetryAttempts = i2;
        this.continueButtonElapsedTimeSeconds = d2;
    }

    public static /* synthetic */ ImproveDoorStepTransparencyFeatureFlag copy$default(ImproveDoorStepTransparencyFeatureFlag improveDoorStepTransparencyFeatureFlag, boolean z2, int i2, double d2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = improveDoorStepTransparencyFeatureFlag.isDoorstepCustomerChoiceSummaryEnabled;
        }
        if ((i3 & 2) != 0) {
            i2 = improveDoorStepTransparencyFeatureFlag.maxNotificationRetryAttempts;
        }
        if ((i3 & 4) != 0) {
            d2 = improveDoorStepTransparencyFeatureFlag.continueButtonElapsedTimeSeconds;
        }
        return improveDoorStepTransparencyFeatureFlag.copy(z2, i2, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsDoorstepCustomerChoiceSummaryEnabled() {
        return this.isDoorstepCustomerChoiceSummaryEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxNotificationRetryAttempts() {
        return this.maxNotificationRetryAttempts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getContinueButtonElapsedTimeSeconds() {
        return this.continueButtonElapsedTimeSeconds;
    }

    public final ImproveDoorStepTransparencyFeatureFlag copy(boolean isDoorstepCustomerChoiceSummaryEnabled, int maxNotificationRetryAttempts, double continueButtonElapsedTimeSeconds) {
        return new ImproveDoorStepTransparencyFeatureFlag(isDoorstepCustomerChoiceSummaryEnabled, maxNotificationRetryAttempts, continueButtonElapsedTimeSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImproveDoorStepTransparencyFeatureFlag)) {
            return false;
        }
        ImproveDoorStepTransparencyFeatureFlag improveDoorStepTransparencyFeatureFlag = (ImproveDoorStepTransparencyFeatureFlag) other;
        return this.isDoorstepCustomerChoiceSummaryEnabled == improveDoorStepTransparencyFeatureFlag.isDoorstepCustomerChoiceSummaryEnabled && this.maxNotificationRetryAttempts == improveDoorStepTransparencyFeatureFlag.maxNotificationRetryAttempts && Double.compare(this.continueButtonElapsedTimeSeconds, improveDoorStepTransparencyFeatureFlag.continueButtonElapsedTimeSeconds) == 0;
    }

    public final double getContinueButtonElapsedTimeSeconds() {
        return this.continueButtonElapsedTimeSeconds;
    }

    public final int getMaxNotificationRetryAttempts() {
        return this.maxNotificationRetryAttempts;
    }

    public int hashCode() {
        return Double.hashCode(this.continueButtonElapsedTimeSeconds) + F$$ExternalSyntheticOutline0.m(this.maxNotificationRetryAttempts, Boolean.hashCode(this.isDoorstepCustomerChoiceSummaryEnabled) * 31, 31);
    }

    public final boolean isDoorstepCustomerChoiceSummaryEnabled() {
        return this.isDoorstepCustomerChoiceSummaryEnabled;
    }

    public String toString() {
        boolean z2 = this.isDoorstepCustomerChoiceSummaryEnabled;
        int i2 = this.maxNotificationRetryAttempts;
        return zzbe$$ExternalSyntheticOutline0.m(ByteBufferAllocator$$ExternalSyntheticLambda0.m("ImproveDoorStepTransparencyFeatureFlag(isDoorstepCustomerChoiceSummaryEnabled=", i2, ", maxNotificationRetryAttempts=", ", continueButtonElapsedTimeSeconds=", z2), this.continueButtonElapsedTimeSeconds, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
