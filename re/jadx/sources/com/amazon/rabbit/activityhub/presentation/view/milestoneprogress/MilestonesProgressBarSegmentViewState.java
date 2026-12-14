package com.amazon.rabbit.activityhub.presentation.view.milestoneprogress;

import a.F$$ExternalSyntheticOutline0;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.activityhub.challengesV2.widget.PromotionMilestoneStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.reactcommunity.rndatetimepicker.Common;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MilestonesProgressBarSegmentViewState.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J?\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010*\u001a\u00020\u00152\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\rR\u0016\u0010\"\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\r¨\u0006."}, d2 = {"Lcom/amazon/rabbit/activityhub/presentation/view/milestoneprogress/MilestonesProgressBarSegmentViewState;", "", "progress", "", TypedValues.AttributesType.S_TARGET, "progressText", "", "outcomeText", "promotionMilestoneStatus", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/PromotionMilestoneStatus;", "<init>", "(IILjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/challengesV2/widget/PromotionMilestoneStatus;)V", "getProgress", "()I", "getTarget", "getProgressText", "()Ljava/lang/String;", "getOutcomeText", "getPromotionMilestoneStatus", "()Lcom/amazon/rabbit/activityhub/challengesV2/widget/PromotionMilestoneStatus;", "isCompleted", "", "()Z", "isStarted", "progressPercentage", "", "getProgressPercentage", "()F", "progressBarColor", "getProgressBarColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", Common.TEXT_COLOR, "getTextColor", "progressIcon", "getProgressIcon", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MilestonesProgressBarSegmentViewState {
    public static final int $stable = 0;
    private final boolean isCompleted;
    private final boolean isStarted;
    private final String outcomeText;
    private final int progress;

    @ColorRes
    private final Integer progressBarColor;

    @DrawableRes
    private final int progressIcon;
    private final float progressPercentage;
    private final String progressText;
    private final PromotionMilestoneStatus promotionMilestoneStatus;
    private final int target;

    @ColorRes
    private final int textColor;

    /* JADX INFO: compiled from: MilestonesProgressBarSegmentViewState.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PromotionMilestoneStatus.values().length];
            try {
                iArr[PromotionMilestoneStatus.UPCOMING_NOT_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PromotionMilestoneStatus.ACTIVE_MILESTONE_LOCKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PromotionMilestoneStatus.ACTIVE_MILESTONE_IN_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PromotionMilestoneStatus.ACTIVE_MILESTONE_COMPLETED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PromotionMilestoneStatus.PROMOTION_COMPLETED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PromotionMilestoneStatus.EXPIRED_NOT_STARTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PromotionMilestoneStatus.EXPIRED_IN_PROGRESS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PromotionMilestoneStatus.EXPIRED_PARTIALLY_COMPLETED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MilestonesProgressBarSegmentViewState(int i2, int i3, String str, String str2, PromotionMilestoneStatus promotionMilestoneStatus) {
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(promotionMilestoneStatus, "promotionMilestoneStatus");
        this.progress = i2;
        this.target = i3;
        this.progressText = str;
        this.outcomeText = str2;
        this.promotionMilestoneStatus = promotionMilestoneStatus;
        this.isCompleted = i2 == i3;
        this.isStarted = i2 > 0;
        this.progressPercentage = (i2 / i3) * 100;
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        Integer numValueOf = null;
        switch (iArr[promotionMilestoneStatus.ordinal()]) {
            case 1:
            case 2:
            case 6:
                break;
            case 3:
            case 4:
                numValueOf = Integer.valueOf(R.color.activityHubChallengesV2MilestoneProgressBarInProgressColor);
                break;
            case 5:
                numValueOf = Integer.valueOf(R.color.activityHubChallengesV2MilestoneProgressBarPromotionCompletedColor);
                break;
            case 7:
                numValueOf = Integer.valueOf(R.color.activityHubChallengesV2MilestoneProgressBarPromotionExpiredColor);
                break;
            case 8:
                numValueOf = Integer.valueOf(R.color.activityHubChallengesV2MilestoneProgressBarPromotionCompletedColor);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.progressBarColor = numValueOf;
        switch (iArr[promotionMilestoneStatus.ordinal()]) {
            case 1:
                i4 = R.color.activityHubChallengesV2MilestoneNotStartedTextColor;
                break;
            case 2:
                i4 = R.color.activityHubChallengesV2MilestoneNotStartedTextColor;
                break;
            case 3:
                i4 = R.color.activityHubChallengesV2MilestoneInProgressTextColor;
                break;
            case 4:
            case 5:
                i4 = R.color.activityHubChallengesV2MilestoneCompletedTextColor;
                break;
            case 6:
                i4 = R.color.activityHubChallengesV2MilestoneNotStartedExpiredTextColor;
                break;
            case 7:
            case 8:
                i4 = R.color.activityHubChallengesV2MilestoneExpiredTextColor;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.textColor = i4;
        switch (iArr[promotionMilestoneStatus.ordinal()]) {
            case 1:
                i5 = R.drawable.challenges_lock_active_locked;
                break;
            case 2:
                i5 = R.drawable.challenges_lock_active_locked;
                break;
            case 3:
                i5 = R.drawable.challenges_lock_active_unlocked;
                break;
            case 4:
                i5 = R.drawable.challenges_milestone_complete;
                break;
            case 5:
                i5 = R.drawable.challenges_promotion_complete;
                break;
            case 6:
                i5 = R.drawable.challenges_lock_expired_locked;
                break;
            case 7:
                i5 = R.drawable.challenges_lock_expired_unlocked;
                break;
            case 8:
                i5 = R.drawable.challenges_lock_expired_unlocked;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.progressIcon = i5;
    }

    public static /* synthetic */ MilestonesProgressBarSegmentViewState copy$default(MilestonesProgressBarSegmentViewState milestonesProgressBarSegmentViewState, int i2, int i3, String str, String str2, PromotionMilestoneStatus promotionMilestoneStatus, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = milestonesProgressBarSegmentViewState.progress;
        }
        if ((i4 & 2) != 0) {
            i3 = milestonesProgressBarSegmentViewState.target;
        }
        if ((i4 & 4) != 0) {
            str = milestonesProgressBarSegmentViewState.progressText;
        }
        if ((i4 & 8) != 0) {
            str2 = milestonesProgressBarSegmentViewState.outcomeText;
        }
        if ((i4 & 16) != 0) {
            promotionMilestoneStatus = milestonesProgressBarSegmentViewState.promotionMilestoneStatus;
        }
        PromotionMilestoneStatus promotionMilestoneStatus2 = promotionMilestoneStatus;
        String str3 = str;
        return milestonesProgressBarSegmentViewState.copy(i2, i3, str3, str2, promotionMilestoneStatus2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProgressText() {
        return this.progressText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOutcomeText() {
        return this.outcomeText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PromotionMilestoneStatus getPromotionMilestoneStatus() {
        return this.promotionMilestoneStatus;
    }

    public final MilestonesProgressBarSegmentViewState copy(int progress, int target, String progressText, String outcomeText, PromotionMilestoneStatus promotionMilestoneStatus) {
        Intrinsics.checkNotNullParameter(promotionMilestoneStatus, "promotionMilestoneStatus");
        return new MilestonesProgressBarSegmentViewState(progress, target, progressText, outcomeText, promotionMilestoneStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MilestonesProgressBarSegmentViewState)) {
            return false;
        }
        MilestonesProgressBarSegmentViewState milestonesProgressBarSegmentViewState = (MilestonesProgressBarSegmentViewState) other;
        return this.progress == milestonesProgressBarSegmentViewState.progress && this.target == milestonesProgressBarSegmentViewState.target && Intrinsics.areEqual(this.progressText, milestonesProgressBarSegmentViewState.progressText) && Intrinsics.areEqual(this.outcomeText, milestonesProgressBarSegmentViewState.outcomeText) && this.promotionMilestoneStatus == milestonesProgressBarSegmentViewState.promotionMilestoneStatus;
    }

    public final String getOutcomeText() {
        return this.outcomeText;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final Integer getProgressBarColor() {
        return this.progressBarColor;
    }

    public final int getProgressIcon() {
        return this.progressIcon;
    }

    public final float getProgressPercentage() {
        return this.progressPercentage;
    }

    public final String getProgressText() {
        return this.progressText;
    }

    public final PromotionMilestoneStatus getPromotionMilestoneStatus() {
        return this.promotionMilestoneStatus;
    }

    public final int getTarget() {
        return this.target;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.target, Integer.hashCode(this.progress) * 31, 31);
        String str = this.progressText;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.outcomeText;
        return this.promotionMilestoneStatus.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    /* JADX INFO: renamed from: isCompleted, reason: from getter */
    public final boolean getIsCompleted() {
        return this.isCompleted;
    }

    /* JADX INFO: renamed from: isStarted, reason: from getter */
    public final boolean getIsStarted() {
        return this.isStarted;
    }

    public String toString() {
        int i2 = this.progress;
        int i3 = this.target;
        String str = this.progressText;
        String str2 = this.outcomeText;
        PromotionMilestoneStatus promotionMilestoneStatus = this.promotionMilestoneStatus;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("MilestonesProgressBarSegmentViewState(progress=", i2, ", target=", i3, ", progressText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str, ", outcomeText=", str2, ", promotionMilestoneStatus=");
        sbM.append(promotionMilestoneStatus);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
