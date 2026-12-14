package com.amazon.rabbit.activityhub.rewards.dial;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: RewardsLevelProgressDialTrackWithIndicatorsViewState.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0017\u0010\u000b\u001a\u00020\u0003¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/dial/RewardsLevelProgressDialTrackWithIndicatorsViewState;", "", "percentage", "", "isRewardsDialActive", "", "<init>", "(FZ)V", "getPercentage", "()F", "()Z", "highlightedSweepAngleDegrees", "getHighlightedSweepAngleDegrees$annotations", "()V", "getHighlightedSweepAngleDegrees", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsLevelProgressDialTrackWithIndicatorsViewState {
    public static final int $stable = 0;
    private final float highlightedSweepAngleDegrees;
    private final boolean isRewardsDialActive;
    private final float percentage;

    public RewardsLevelProgressDialTrackWithIndicatorsViewState(float f2, boolean z2) {
        this.percentage = f2;
        this.isRewardsDialActive = z2;
        this.highlightedSweepAngleDegrees = (180 * f2) / 100;
    }

    public static /* synthetic */ RewardsLevelProgressDialTrackWithIndicatorsViewState copy$default(RewardsLevelProgressDialTrackWithIndicatorsViewState rewardsLevelProgressDialTrackWithIndicatorsViewState, float f2, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = rewardsLevelProgressDialTrackWithIndicatorsViewState.percentage;
        }
        if ((i2 & 2) != 0) {
            z2 = rewardsLevelProgressDialTrackWithIndicatorsViewState.isRewardsDialActive;
        }
        return rewardsLevelProgressDialTrackWithIndicatorsViewState.copy(f2, z2);
    }

    public static /* synthetic */ void getHighlightedSweepAngleDegrees$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getPercentage() {
        return this.percentage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsRewardsDialActive() {
        return this.isRewardsDialActive;
    }

    public final RewardsLevelProgressDialTrackWithIndicatorsViewState copy(float percentage, boolean isRewardsDialActive) {
        return new RewardsLevelProgressDialTrackWithIndicatorsViewState(percentage, isRewardsDialActive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsLevelProgressDialTrackWithIndicatorsViewState)) {
            return false;
        }
        RewardsLevelProgressDialTrackWithIndicatorsViewState rewardsLevelProgressDialTrackWithIndicatorsViewState = (RewardsLevelProgressDialTrackWithIndicatorsViewState) other;
        return Float.compare(this.percentage, rewardsLevelProgressDialTrackWithIndicatorsViewState.percentage) == 0 && this.isRewardsDialActive == rewardsLevelProgressDialTrackWithIndicatorsViewState.isRewardsDialActive;
    }

    public final float getHighlightedSweepAngleDegrees() {
        return this.highlightedSweepAngleDegrees;
    }

    public final float getPercentage() {
        return this.percentage;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isRewardsDialActive) + (Float.hashCode(this.percentage) * 31);
    }

    public final boolean isRewardsDialActive() {
        return this.isRewardsDialActive;
    }

    public String toString() {
        return "RewardsLevelProgressDialTrackWithIndicatorsViewState(percentage=" + this.percentage + ", isRewardsDialActive=" + this.isRewardsDialActive + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
