package com.amazon.rabbit.activityhub.rewards.dial;

import a.F$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RewardsLevelProgressDialViewState.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001'B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0015\u001a\u00020\u0016J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0002J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003JO\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\"\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014¨\u0006("}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/dial/RewardsLevelProgressDialViewState;", "", "totalPointsEarnedInWindow", "", "tier0PointThreshold", "tier1PointThreshold", "tier2PointThreshold", "tier3PointThreshold", "tier4PointThreshold", "isRewardsDialActive", "", "<init>", "(IIIIIIZ)V", "getTotalPointsEarnedInWindow", "()I", "getTier0PointThreshold", "getTier1PointThreshold", "getTier2PointThreshold", "getTier3PointThreshold", "getTier4PointThreshold", "()Z", "getPointsEarnedAsPercentage", "", "segmentStartPercentage", "pointsEarnedWithInLevel", "pointsInLevel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsLevelProgressDialViewState {
    public static final int $stable = 0;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final float EACH_SEGMENT_SIZE_PERCENTAGE = 25.0f;

    @Deprecated
    public static final float FOURTH_SEGMENT_START_PERCENTAGE = 75.0f;

    @Deprecated
    public static final float OVER_FORTH_SEGMENT_START_PERCENTAGE = 110.0f;

    @Deprecated
    public static final float SECOND_SEGMENT_START_PERCENTAGE = 25.0f;

    @Deprecated
    public static final float THIRD_SEGMENT_START_PERCENTAGE = 50.0f;
    private final boolean isRewardsDialActive;
    private final int tier0PointThreshold;
    private final int tier1PointThreshold;
    private final int tier2PointThreshold;
    private final int tier3PointThreshold;
    private final int tier4PointThreshold;
    private final int totalPointsEarnedInWindow;

    /* JADX INFO: compiled from: RewardsLevelProgressDialViewState.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/dial/RewardsLevelProgressDialViewState$Companion;", "", "<init>", "()V", "EACH_SEGMENT_SIZE_PERCENTAGE", "", "SECOND_SEGMENT_START_PERCENTAGE", "THIRD_SEGMENT_START_PERCENTAGE", "FOURTH_SEGMENT_START_PERCENTAGE", "OVER_FORTH_SEGMENT_START_PERCENTAGE", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public RewardsLevelProgressDialViewState(int i2, int i3, int i4, int i5, int i6, int i7, boolean z2) {
        this.totalPointsEarnedInWindow = i2;
        this.tier0PointThreshold = i3;
        this.tier1PointThreshold = i4;
        this.tier2PointThreshold = i5;
        this.tier3PointThreshold = i6;
        this.tier4PointThreshold = i7;
        this.isRewardsDialActive = z2;
    }

    public static /* synthetic */ RewardsLevelProgressDialViewState copy$default(RewardsLevelProgressDialViewState rewardsLevelProgressDialViewState, int i2, int i3, int i4, int i5, int i6, int i7, boolean z2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i2 = rewardsLevelProgressDialViewState.totalPointsEarnedInWindow;
        }
        if ((i8 & 2) != 0) {
            i3 = rewardsLevelProgressDialViewState.tier0PointThreshold;
        }
        if ((i8 & 4) != 0) {
            i4 = rewardsLevelProgressDialViewState.tier1PointThreshold;
        }
        if ((i8 & 8) != 0) {
            i5 = rewardsLevelProgressDialViewState.tier2PointThreshold;
        }
        if ((i8 & 16) != 0) {
            i6 = rewardsLevelProgressDialViewState.tier3PointThreshold;
        }
        if ((i8 & 32) != 0) {
            i7 = rewardsLevelProgressDialViewState.tier4PointThreshold;
        }
        if ((i8 & 64) != 0) {
            z2 = rewardsLevelProgressDialViewState.isRewardsDialActive;
        }
        int i9 = i7;
        boolean z3 = z2;
        int i10 = i6;
        int i11 = i4;
        return rewardsLevelProgressDialViewState.copy(i2, i3, i11, i5, i10, i9, z3);
    }

    private final float getPointsEarnedAsPercentage(float segmentStartPercentage, int pointsEarnedWithInLevel, int pointsInLevel) {
        return pointsInLevel == 0 ? segmentStartPercentage : ((pointsEarnedWithInLevel * 25.0f) / pointsInLevel) + segmentStartPercentage;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTotalPointsEarnedInWindow() {
        return this.totalPointsEarnedInWindow;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTier0PointThreshold() {
        return this.tier0PointThreshold;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTier1PointThreshold() {
        return this.tier1PointThreshold;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTier2PointThreshold() {
        return this.tier2PointThreshold;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTier3PointThreshold() {
        return this.tier3PointThreshold;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTier4PointThreshold() {
        return this.tier4PointThreshold;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsRewardsDialActive() {
        return this.isRewardsDialActive;
    }

    public final RewardsLevelProgressDialViewState copy(int totalPointsEarnedInWindow, int tier0PointThreshold, int tier1PointThreshold, int tier2PointThreshold, int tier3PointThreshold, int tier4PointThreshold, boolean isRewardsDialActive) {
        return new RewardsLevelProgressDialViewState(totalPointsEarnedInWindow, tier0PointThreshold, tier1PointThreshold, tier2PointThreshold, tier3PointThreshold, tier4PointThreshold, isRewardsDialActive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsLevelProgressDialViewState)) {
            return false;
        }
        RewardsLevelProgressDialViewState rewardsLevelProgressDialViewState = (RewardsLevelProgressDialViewState) other;
        return this.totalPointsEarnedInWindow == rewardsLevelProgressDialViewState.totalPointsEarnedInWindow && this.tier0PointThreshold == rewardsLevelProgressDialViewState.tier0PointThreshold && this.tier1PointThreshold == rewardsLevelProgressDialViewState.tier1PointThreshold && this.tier2PointThreshold == rewardsLevelProgressDialViewState.tier2PointThreshold && this.tier3PointThreshold == rewardsLevelProgressDialViewState.tier3PointThreshold && this.tier4PointThreshold == rewardsLevelProgressDialViewState.tier4PointThreshold && this.isRewardsDialActive == rewardsLevelProgressDialViewState.isRewardsDialActive;
    }

    public final float getPointsEarnedAsPercentage() {
        int i2 = this.tier1PointThreshold;
        int i3 = this.totalPointsEarnedInWindow;
        if (i2 >= i3) {
            int i4 = this.tier0PointThreshold;
            return getPointsEarnedAsPercentage(0.0f, i3 - i4, i2 - i4);
        }
        int i5 = this.tier2PointThreshold;
        if (i5 >= i3) {
            return getPointsEarnedAsPercentage(25.0f, i3 - i2, i5 - i2);
        }
        int i6 = this.tier3PointThreshold;
        if (i6 >= i3) {
            return getPointsEarnedAsPercentage(50.0f, i3 - i5, i6 - i5);
        }
        int i7 = this.tier4PointThreshold;
        if (i7 < i3) {
            return 110.0f;
        }
        return getPointsEarnedAsPercentage(75.0f, i3 - i6, i7 - i6);
    }

    public final int getTier0PointThreshold() {
        return this.tier0PointThreshold;
    }

    public final int getTier1PointThreshold() {
        return this.tier1PointThreshold;
    }

    public final int getTier2PointThreshold() {
        return this.tier2PointThreshold;
    }

    public final int getTier3PointThreshold() {
        return this.tier3PointThreshold;
    }

    public final int getTier4PointThreshold() {
        return this.tier4PointThreshold;
    }

    public final int getTotalPointsEarnedInWindow() {
        return this.totalPointsEarnedInWindow;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isRewardsDialActive) + F$$ExternalSyntheticOutline0.m(this.tier4PointThreshold, F$$ExternalSyntheticOutline0.m(this.tier3PointThreshold, F$$ExternalSyntheticOutline0.m(this.tier2PointThreshold, F$$ExternalSyntheticOutline0.m(this.tier1PointThreshold, F$$ExternalSyntheticOutline0.m(this.tier0PointThreshold, Integer.hashCode(this.totalPointsEarnedInWindow) * 31, 31), 31), 31), 31), 31);
    }

    public final boolean isRewardsDialActive() {
        return this.isRewardsDialActive;
    }

    public String toString() {
        int i2 = this.totalPointsEarnedInWindow;
        int i3 = this.tier0PointThreshold;
        int i4 = this.tier1PointThreshold;
        int i5 = this.tier2PointThreshold;
        int i6 = this.tier3PointThreshold;
        int i7 = this.tier4PointThreshold;
        boolean z2 = this.isRewardsDialActive;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("RewardsLevelProgressDialViewState(totalPointsEarnedInWindow=", i2, ", tier0PointThreshold=", i3, ", tier1PointThreshold=");
        MetricSchema$$ExternalSyntheticOutline1.m(i4, i5, ", tier2PointThreshold=", ", tier3PointThreshold=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i6, i7, ", tier4PointThreshold=", ", isRewardsDialActive=", sbM);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
