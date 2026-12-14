package com.amazon.rabbit.activityhub.rewards;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.rewards.model.DriverRewardsContent;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardLevelUtils.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\t¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/RewardLevelUtils;", "", "<init>", "()V", "getIsMaintainingLevel", "", "rewardLevel", "", "rewardsDocument", "Lcom/amazon/rabbit/activityhub/rewards/model/DriverRewardsContent;", "getHasAchievedLevelThisWindow", "rewardLevelOrdinal", "getRewardLevelExpiryTime", "Ljava/time/ZonedDateTime;", "getPointsNeededToUnlockTier", "tierThreshold", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardLevelUtils {
    public static final int $stable = 0;
    public static final RewardLevelUtils INSTANCE = new RewardLevelUtils();

    private RewardLevelUtils() {
    }

    public final boolean getHasAchievedLevelThisWindow(int rewardLevelOrdinal, DriverRewardsContent rewardsDocument) {
        Intrinsics.checkNotNullParameter(rewardsDocument, "rewardsDocument");
        return rewardsDocument.getRewardsInformation().getCurrentWindowRewardTierValue() >= ((long) rewardLevelOrdinal);
    }

    public final boolean getIsMaintainingLevel(int rewardLevel, DriverRewardsContent rewardsDocument) {
        Intrinsics.checkNotNullParameter(rewardsDocument, "rewardsDocument");
        long j2 = rewardLevel;
        return rewardsDocument.getRewardsInformation().getCurrentWindowRewardTierValue() < j2 && rewardsDocument.getRewardsInformation().getPreviousWindowRewardTierValue() >= j2;
    }

    public final int getPointsNeededToUnlockTier(long tierThreshold, DriverRewardsContent rewardsDocument) {
        Intrinsics.checkNotNullParameter(rewardsDocument, "rewardsDocument");
        long totalPointsEarnedInWindow = tierThreshold - rewardsDocument.getRewardsInformation().getTotalPointsEarnedInWindow();
        if (totalPointsEarnedInWindow > 0) {
            return (int) totalPointsEarnedInWindow;
        }
        return 0;
    }

    public final ZonedDateTime getRewardLevelExpiryTime(int rewardLevel, DriverRewardsContent rewardsDocument) {
        Intrinsics.checkNotNullParameter(rewardsDocument, "rewardsDocument");
        return getIsMaintainingLevel(rewardLevel, rewardsDocument) ? rewardsDocument.getRewardsInformation().getCurrentEarningWindowEndDateTime() : rewardsDocument.getRewardsInformation().getRewardTierExpiryDateTime();
    }
}
