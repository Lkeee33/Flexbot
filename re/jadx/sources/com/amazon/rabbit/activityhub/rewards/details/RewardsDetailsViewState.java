package com.amazon.rabbit.activityhub.rewards.details;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.resources.StringKey;
import com.amazon.rabbit.activityhub.rewards.RewardMultiplierUtils;
import com.amazon.rabbit.activityhub.rewards.dial.RewardsLevelProgressDialViewState;
import com.amazon.rabbit.activityhub.rewards.marketplace.view.RewardsMarketplaceViewState;
import com.amazon.rabbit.activityhub.rewards.model.BannerItem;
import com.amazon.rabbit.activityhub.standings.model.ProviderStanding;
import com.amazon.rabbit.activityhub.statemachine.ActivityHubStateMachineSynchronizer;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.time.ZonedDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: RewardsDetailsInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bD\b\u0087\b\u0018\u00002\u00020\u0001Bý\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u0006\u0012\b\b\u0002\u0010!\u001a\u00020\u000b\u0012\b\b\u0002\u0010\"\u001a\u00020\u000b\u0012\b\b\u0002\u0010#\u001a\u00020\u000b\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'¢\u0006\u0004\b(\u0010)J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\u000f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010Q\u001a\u00020\u000bHÆ\u0003J\t\u0010R\u001a\u00020\rHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010Y\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010?J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010[\u001a\u00020\u000bHÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\t\u0010]\u001a\u00020\u001dHÆ\u0003J\t\u0010^\u001a\u00020\u001dHÆ\u0003J\u0011\u0010_\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u0006HÆ\u0003J\t\u0010`\u001a\u00020\u000bHÆ\u0003J\t\u0010a\u001a\u00020\u000bHÆ\u0003J\t\u0010b\u001a\u00020\u000bHÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010%HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010'HÆ\u0003J¤\u0002\u0010e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00062\b\b\u0002\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u000b2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'HÆ\u0001¢\u0006\u0002\u0010fJ\u0014\u0010g\u001a\u00020\u000b2\b\u0010h\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010i\u001a\u00020\rHÖ\u0081\u0004J\n\u0010j\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u00101R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b:\u00109R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b=\u0010<R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010@\u001a\u0004\b>\u0010?R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\bA\u00109R\u0011\u0010\u0019\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\bB\u00101R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0011\u0010\u001e\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\bG\u0010FR\u0019\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bH\u0010.R\u0011\u0010!\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u00101R\u0011\u0010\"\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u00101R\u0011\u0010#\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u00101R\u0013\u0010$\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0013\u0010&\u001a\u0004\u0018\u00010'¢\u0006\b\n\u0000\u001a\u0004\bK\u0010L¨\u0006k"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/details/RewardsDetailsViewState;", "", "currentRewardTier", "", "actualRewardTier", "tierDefinitions", "", "Lcom/amazon/rabbit/activityhub/rewards/details/TierViewState;", "standingBucket", "Lcom/amazon/rabbit/activityhub/standings/model/ProviderStanding$StandingBucket;", "isAtRisk", "", "points", "", "pointMultipliers", "Lcom/amazon/rabbit/activityhub/rewards/RewardMultiplierUtils$Multipliers;", "pointsMultiplierMessageId", "Lcom/amazon/rabbit/activityhub/resources/StringKey;", "earningDeadline", "Ljava/time/ZonedDateTime;", "rewardAvailability", "rewardToDisplay", "lastEarnedReward", "nextTierIndex", "lastUpdatedDateTime", "showLearnMoreModal", "rewardsHistoryViewState", "Lcom/amazon/rabbit/activityhub/rewards/details/RewardsHistoryViewState;", "earningWindowStartPrettyDate", "", "earningWindowEndPrettyDate", "bannerItems", "Lcom/amazon/rabbit/activityhub/rewards/model/BannerItem;", ActivityHubStateMachineSynchronizer.IS_REWARDS_MARKETPLACE_ENABLED, ActivityHubStateMachineSynchronizer.IS_REWARDS_PROGRESS_DIAL_ENABLED, ActivityHubStateMachineSynchronizer.IS_PREFERRED_SCHEDULING_DISABLED, "rewardsMarketplaceViewState", "Lcom/amazon/rabbit/activityhub/rewards/marketplace/view/RewardsMarketplaceViewState;", "rewardsLevelProgressDialViewState", "Lcom/amazon/rabbit/activityhub/rewards/dial/RewardsLevelProgressDialViewState;", "<init>", "(JJLjava/util/List;Lcom/amazon/rabbit/activityhub/standings/model/ProviderStanding$StandingBucket;ZILcom/amazon/rabbit/activityhub/rewards/RewardMultiplierUtils$Multipliers;Lcom/amazon/rabbit/activityhub/resources/StringKey;Ljava/time/ZonedDateTime;Ljava/time/ZonedDateTime;Lcom/amazon/rabbit/activityhub/rewards/details/TierViewState;Lcom/amazon/rabbit/activityhub/rewards/details/TierViewState;Ljava/lang/Integer;Ljava/time/ZonedDateTime;ZLcom/amazon/rabbit/activityhub/rewards/details/RewardsHistoryViewState;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZZLcom/amazon/rabbit/activityhub/rewards/marketplace/view/RewardsMarketplaceViewState;Lcom/amazon/rabbit/activityhub/rewards/dial/RewardsLevelProgressDialViewState;)V", "getCurrentRewardTier", "()J", "getActualRewardTier", "getTierDefinitions", "()Ljava/util/List;", "getStandingBucket", "()Lcom/amazon/rabbit/activityhub/standings/model/ProviderStanding$StandingBucket;", "()Z", "getPoints", "()I", "getPointMultipliers", "()Lcom/amazon/rabbit/activityhub/rewards/RewardMultiplierUtils$Multipliers;", "getPointsMultiplierMessageId", "()Lcom/amazon/rabbit/activityhub/resources/StringKey;", "getEarningDeadline", "()Ljava/time/ZonedDateTime;", "getRewardAvailability", "getRewardToDisplay", "()Lcom/amazon/rabbit/activityhub/rewards/details/TierViewState;", "getLastEarnedReward", "getNextTierIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLastUpdatedDateTime", "getShowLearnMoreModal", "getRewardsHistoryViewState", "()Lcom/amazon/rabbit/activityhub/rewards/details/RewardsHistoryViewState;", "getEarningWindowStartPrettyDate", "()Ljava/lang/String;", "getEarningWindowEndPrettyDate", "getBannerItems", "getRewardsMarketplaceViewState", "()Lcom/amazon/rabbit/activityhub/rewards/marketplace/view/RewardsMarketplaceViewState;", "getRewardsLevelProgressDialViewState", "()Lcom/amazon/rabbit/activityhub/rewards/dial/RewardsLevelProgressDialViewState;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "copy", "(JJLjava/util/List;Lcom/amazon/rabbit/activityhub/standings/model/ProviderStanding$StandingBucket;ZILcom/amazon/rabbit/activityhub/rewards/RewardMultiplierUtils$Multipliers;Lcom/amazon/rabbit/activityhub/resources/StringKey;Ljava/time/ZonedDateTime;Ljava/time/ZonedDateTime;Lcom/amazon/rabbit/activityhub/rewards/details/TierViewState;Lcom/amazon/rabbit/activityhub/rewards/details/TierViewState;Ljava/lang/Integer;Ljava/time/ZonedDateTime;ZLcom/amazon/rabbit/activityhub/rewards/details/RewardsHistoryViewState;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZZLcom/amazon/rabbit/activityhub/rewards/marketplace/view/RewardsMarketplaceViewState;Lcom/amazon/rabbit/activityhub/rewards/dial/RewardsLevelProgressDialViewState;)Lcom/amazon/rabbit/activityhub/rewards/details/RewardsDetailsViewState;", "equals", "other", "hashCode", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsDetailsViewState {
    public static final int $stable = 8;
    private final long actualRewardTier;
    private final List<BannerItem> bannerItems;
    private final long currentRewardTier;
    private final ZonedDateTime earningDeadline;
    private final String earningWindowEndPrettyDate;
    private final String earningWindowStartPrettyDate;
    private final boolean isAtRisk;
    private final boolean isPreferredSchedulingDisabled;
    private final boolean isRewardsMarketplaceEnabled;
    private final boolean isRewardsProgressDialEnabled;
    private final TierViewState lastEarnedReward;
    private final ZonedDateTime lastUpdatedDateTime;
    private final Integer nextTierIndex;
    private final RewardMultiplierUtils.Multipliers pointMultipliers;
    private final int points;
    private final StringKey pointsMultiplierMessageId;
    private final ZonedDateTime rewardAvailability;
    private final TierViewState rewardToDisplay;
    private final RewardsHistoryViewState rewardsHistoryViewState;
    private final RewardsLevelProgressDialViewState rewardsLevelProgressDialViewState;
    private final RewardsMarketplaceViewState rewardsMarketplaceViewState;
    private final boolean showLearnMoreModal;
    private final ProviderStanding.StandingBucket standingBucket;
    private final List<TierViewState> tierDefinitions;

    public RewardsDetailsViewState(long j2, long j3, List<TierViewState> tierDefinitions, ProviderStanding.StandingBucket standingBucket, boolean z2, int i2, RewardMultiplierUtils.Multipliers multipliers, StringKey stringKey, ZonedDateTime zonedDateTime, ZonedDateTime zonedDateTime2, TierViewState tierViewState, TierViewState tierViewState2, Integer num, ZonedDateTime zonedDateTime3, boolean z3, RewardsHistoryViewState rewardsHistoryViewState, String earningWindowStartPrettyDate, String earningWindowEndPrettyDate, List<BannerItem> list, boolean z4, boolean z5, boolean z6, RewardsMarketplaceViewState rewardsMarketplaceViewState, RewardsLevelProgressDialViewState rewardsLevelProgressDialViewState) {
        Intrinsics.checkNotNullParameter(tierDefinitions, "tierDefinitions");
        Intrinsics.checkNotNullParameter(earningWindowStartPrettyDate, "earningWindowStartPrettyDate");
        Intrinsics.checkNotNullParameter(earningWindowEndPrettyDate, "earningWindowEndPrettyDate");
        this.currentRewardTier = j2;
        this.actualRewardTier = j3;
        this.tierDefinitions = tierDefinitions;
        this.standingBucket = standingBucket;
        this.isAtRisk = z2;
        this.points = i2;
        this.pointMultipliers = multipliers;
        this.pointsMultiplierMessageId = stringKey;
        this.earningDeadline = zonedDateTime;
        this.rewardAvailability = zonedDateTime2;
        this.rewardToDisplay = tierViewState;
        this.lastEarnedReward = tierViewState2;
        this.nextTierIndex = num;
        this.lastUpdatedDateTime = zonedDateTime3;
        this.showLearnMoreModal = z3;
        this.rewardsHistoryViewState = rewardsHistoryViewState;
        this.earningWindowStartPrettyDate = earningWindowStartPrettyDate;
        this.earningWindowEndPrettyDate = earningWindowEndPrettyDate;
        this.bannerItems = list;
        this.isRewardsMarketplaceEnabled = z4;
        this.isRewardsProgressDialEnabled = z5;
        this.isPreferredSchedulingDisabled = z6;
        this.rewardsMarketplaceViewState = rewardsMarketplaceViewState;
        this.rewardsLevelProgressDialViewState = rewardsLevelProgressDialViewState;
    }

    public /* synthetic */ RewardsDetailsViewState(long j2, long j3, List list, ProviderStanding.StandingBucket standingBucket, boolean z2, int i2, RewardMultiplierUtils.Multipliers multipliers, StringKey stringKey, ZonedDateTime zonedDateTime, ZonedDateTime zonedDateTime2, TierViewState tierViewState, TierViewState tierViewState2, Integer num, ZonedDateTime zonedDateTime3, boolean z3, RewardsHistoryViewState rewardsHistoryViewState, String str, String str2, List list2, boolean z4, boolean z5, boolean z6, RewardsMarketplaceViewState rewardsMarketplaceViewState, RewardsLevelProgressDialViewState rewardsLevelProgressDialViewState, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, j3, list, standingBucket, z2, i2, multipliers, stringKey, zonedDateTime, zonedDateTime2, tierViewState, tierViewState2, num, zonedDateTime3, (i3 & 16384) != 0 ? false : z3, (32768 & i3) != 0 ? null : rewardsHistoryViewState, str, str2, (262144 & i3) != 0 ? null : list2, (524288 & i3) != 0 ? false : z4, (1048576 & i3) != 0 ? false : z5, (2097152 & i3) != 0 ? false : z6, (4194304 & i3) != 0 ? null : rewardsMarketplaceViewState, (i3 & 8388608) != 0 ? null : rewardsLevelProgressDialViewState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RewardsDetailsViewState copy$default(RewardsDetailsViewState rewardsDetailsViewState, long j2, long j3, List list, ProviderStanding.StandingBucket standingBucket, boolean z2, int i2, RewardMultiplierUtils.Multipliers multipliers, StringKey stringKey, ZonedDateTime zonedDateTime, ZonedDateTime zonedDateTime2, TierViewState tierViewState, TierViewState tierViewState2, Integer num, ZonedDateTime zonedDateTime3, boolean z3, RewardsHistoryViewState rewardsHistoryViewState, String str, String str2, List list2, boolean z4, boolean z5, boolean z6, RewardsMarketplaceViewState rewardsMarketplaceViewState, RewardsLevelProgressDialViewState rewardsLevelProgressDialViewState, int i3, Object obj) {
        RewardsLevelProgressDialViewState rewardsLevelProgressDialViewState2;
        RewardsMarketplaceViewState rewardsMarketplaceViewState2;
        long j4 = (i3 & 1) != 0 ? rewardsDetailsViewState.currentRewardTier : j2;
        long j5 = (i3 & 2) != 0 ? rewardsDetailsViewState.actualRewardTier : j3;
        List list3 = (i3 & 4) != 0 ? rewardsDetailsViewState.tierDefinitions : list;
        ProviderStanding.StandingBucket standingBucket2 = (i3 & 8) != 0 ? rewardsDetailsViewState.standingBucket : standingBucket;
        boolean z7 = (i3 & 16) != 0 ? rewardsDetailsViewState.isAtRisk : z2;
        int i4 = (i3 & 32) != 0 ? rewardsDetailsViewState.points : i2;
        RewardMultiplierUtils.Multipliers multipliers2 = (i3 & 64) != 0 ? rewardsDetailsViewState.pointMultipliers : multipliers;
        StringKey stringKey2 = (i3 & 128) != 0 ? rewardsDetailsViewState.pointsMultiplierMessageId : stringKey;
        ZonedDateTime zonedDateTime4 = (i3 & 256) != 0 ? rewardsDetailsViewState.earningDeadline : zonedDateTime;
        ZonedDateTime zonedDateTime5 = (i3 & 512) != 0 ? rewardsDetailsViewState.rewardAvailability : zonedDateTime2;
        TierViewState tierViewState3 = (i3 & 1024) != 0 ? rewardsDetailsViewState.rewardToDisplay : tierViewState;
        TierViewState tierViewState4 = (i3 & 2048) != 0 ? rewardsDetailsViewState.lastEarnedReward : tierViewState2;
        long j6 = j4;
        Integer num2 = (i3 & 4096) != 0 ? rewardsDetailsViewState.nextTierIndex : num;
        ZonedDateTime zonedDateTime6 = (i3 & 8192) != 0 ? rewardsDetailsViewState.lastUpdatedDateTime : zonedDateTime3;
        Integer num3 = num2;
        boolean z8 = (i3 & 16384) != 0 ? rewardsDetailsViewState.showLearnMoreModal : z3;
        RewardsHistoryViewState rewardsHistoryViewState2 = (i3 & 32768) != 0 ? rewardsDetailsViewState.rewardsHistoryViewState : rewardsHistoryViewState;
        String str3 = (i3 & 65536) != 0 ? rewardsDetailsViewState.earningWindowStartPrettyDate : str;
        String str4 = (i3 & 131072) != 0 ? rewardsDetailsViewState.earningWindowEndPrettyDate : str2;
        List list4 = (i3 & 262144) != 0 ? rewardsDetailsViewState.bannerItems : list2;
        boolean z9 = (i3 & 524288) != 0 ? rewardsDetailsViewState.isRewardsMarketplaceEnabled : z4;
        boolean z10 = (i3 & 1048576) != 0 ? rewardsDetailsViewState.isRewardsProgressDialEnabled : z5;
        boolean z11 = (i3 & 2097152) != 0 ? rewardsDetailsViewState.isPreferredSchedulingDisabled : z6;
        RewardsMarketplaceViewState rewardsMarketplaceViewState3 = (i3 & 4194304) != 0 ? rewardsDetailsViewState.rewardsMarketplaceViewState : rewardsMarketplaceViewState;
        if ((i3 & 8388608) != 0) {
            rewardsMarketplaceViewState2 = rewardsMarketplaceViewState3;
            rewardsLevelProgressDialViewState2 = rewardsDetailsViewState.rewardsLevelProgressDialViewState;
        } else {
            rewardsLevelProgressDialViewState2 = rewardsLevelProgressDialViewState;
            rewardsMarketplaceViewState2 = rewardsMarketplaceViewState3;
        }
        return rewardsDetailsViewState.copy(j6, j5, list3, standingBucket2, z7, i4, multipliers2, stringKey2, zonedDateTime4, zonedDateTime5, tierViewState3, tierViewState4, num3, zonedDateTime6, z8, rewardsHistoryViewState2, str3, str4, list4, z9, z10, z11, rewardsMarketplaceViewState2, rewardsLevelProgressDialViewState2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getCurrentRewardTier() {
        return this.currentRewardTier;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ZonedDateTime getRewardAvailability() {
        return this.rewardAvailability;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TierViewState getRewardToDisplay() {
        return this.rewardToDisplay;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final TierViewState getLastEarnedReward() {
        return this.lastEarnedReward;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getNextTierIndex() {
        return this.nextTierIndex;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ZonedDateTime getLastUpdatedDateTime() {
        return this.lastUpdatedDateTime;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getShowLearnMoreModal() {
        return this.showLearnMoreModal;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final RewardsHistoryViewState getRewardsHistoryViewState() {
        return this.rewardsHistoryViewState;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getEarningWindowStartPrettyDate() {
        return this.earningWindowStartPrettyDate;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getEarningWindowEndPrettyDate() {
        return this.earningWindowEndPrettyDate;
    }

    public final List<BannerItem> component19() {
        return this.bannerItems;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getActualRewardTier() {
        return this.actualRewardTier;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getIsRewardsMarketplaceEnabled() {
        return this.isRewardsMarketplaceEnabled;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getIsRewardsProgressDialEnabled() {
        return this.isRewardsProgressDialEnabled;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getIsPreferredSchedulingDisabled() {
        return this.isPreferredSchedulingDisabled;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final RewardsMarketplaceViewState getRewardsMarketplaceViewState() {
        return this.rewardsMarketplaceViewState;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final RewardsLevelProgressDialViewState getRewardsLevelProgressDialViewState() {
        return this.rewardsLevelProgressDialViewState;
    }

    public final List<TierViewState> component3() {
        return this.tierDefinitions;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ProviderStanding.StandingBucket getStandingBucket() {
        return this.standingBucket;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsAtRisk() {
        return this.isAtRisk;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPoints() {
        return this.points;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final RewardMultiplierUtils.Multipliers getPointMultipliers() {
        return this.pointMultipliers;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final StringKey getPointsMultiplierMessageId() {
        return this.pointsMultiplierMessageId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ZonedDateTime getEarningDeadline() {
        return this.earningDeadline;
    }

    public final RewardsDetailsViewState copy(long currentRewardTier, long actualRewardTier, List<TierViewState> tierDefinitions, ProviderStanding.StandingBucket standingBucket, boolean isAtRisk, int points, RewardMultiplierUtils.Multipliers pointMultipliers, StringKey pointsMultiplierMessageId, ZonedDateTime earningDeadline, ZonedDateTime rewardAvailability, TierViewState rewardToDisplay, TierViewState lastEarnedReward, Integer nextTierIndex, ZonedDateTime lastUpdatedDateTime, boolean showLearnMoreModal, RewardsHistoryViewState rewardsHistoryViewState, String earningWindowStartPrettyDate, String earningWindowEndPrettyDate, List<BannerItem> bannerItems, boolean isRewardsMarketplaceEnabled, boolean isRewardsProgressDialEnabled, boolean isPreferredSchedulingDisabled, RewardsMarketplaceViewState rewardsMarketplaceViewState, RewardsLevelProgressDialViewState rewardsLevelProgressDialViewState) {
        Intrinsics.checkNotNullParameter(tierDefinitions, "tierDefinitions");
        Intrinsics.checkNotNullParameter(earningWindowStartPrettyDate, "earningWindowStartPrettyDate");
        Intrinsics.checkNotNullParameter(earningWindowEndPrettyDate, "earningWindowEndPrettyDate");
        return new RewardsDetailsViewState(currentRewardTier, actualRewardTier, tierDefinitions, standingBucket, isAtRisk, points, pointMultipliers, pointsMultiplierMessageId, earningDeadline, rewardAvailability, rewardToDisplay, lastEarnedReward, nextTierIndex, lastUpdatedDateTime, showLearnMoreModal, rewardsHistoryViewState, earningWindowStartPrettyDate, earningWindowEndPrettyDate, bannerItems, isRewardsMarketplaceEnabled, isRewardsProgressDialEnabled, isPreferredSchedulingDisabled, rewardsMarketplaceViewState, rewardsLevelProgressDialViewState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsDetailsViewState)) {
            return false;
        }
        RewardsDetailsViewState rewardsDetailsViewState = (RewardsDetailsViewState) other;
        return this.currentRewardTier == rewardsDetailsViewState.currentRewardTier && this.actualRewardTier == rewardsDetailsViewState.actualRewardTier && Intrinsics.areEqual(this.tierDefinitions, rewardsDetailsViewState.tierDefinitions) && this.standingBucket == rewardsDetailsViewState.standingBucket && this.isAtRisk == rewardsDetailsViewState.isAtRisk && this.points == rewardsDetailsViewState.points && Intrinsics.areEqual(this.pointMultipliers, rewardsDetailsViewState.pointMultipliers) && this.pointsMultiplierMessageId == rewardsDetailsViewState.pointsMultiplierMessageId && Intrinsics.areEqual(this.earningDeadline, rewardsDetailsViewState.earningDeadline) && Intrinsics.areEqual(this.rewardAvailability, rewardsDetailsViewState.rewardAvailability) && Intrinsics.areEqual(this.rewardToDisplay, rewardsDetailsViewState.rewardToDisplay) && Intrinsics.areEqual(this.lastEarnedReward, rewardsDetailsViewState.lastEarnedReward) && Intrinsics.areEqual(this.nextTierIndex, rewardsDetailsViewState.nextTierIndex) && Intrinsics.areEqual(this.lastUpdatedDateTime, rewardsDetailsViewState.lastUpdatedDateTime) && this.showLearnMoreModal == rewardsDetailsViewState.showLearnMoreModal && Intrinsics.areEqual(this.rewardsHistoryViewState, rewardsDetailsViewState.rewardsHistoryViewState) && Intrinsics.areEqual(this.earningWindowStartPrettyDate, rewardsDetailsViewState.earningWindowStartPrettyDate) && Intrinsics.areEqual(this.earningWindowEndPrettyDate, rewardsDetailsViewState.earningWindowEndPrettyDate) && Intrinsics.areEqual(this.bannerItems, rewardsDetailsViewState.bannerItems) && this.isRewardsMarketplaceEnabled == rewardsDetailsViewState.isRewardsMarketplaceEnabled && this.isRewardsProgressDialEnabled == rewardsDetailsViewState.isRewardsProgressDialEnabled && this.isPreferredSchedulingDisabled == rewardsDetailsViewState.isPreferredSchedulingDisabled && Intrinsics.areEqual(this.rewardsMarketplaceViewState, rewardsDetailsViewState.rewardsMarketplaceViewState) && Intrinsics.areEqual(this.rewardsLevelProgressDialViewState, rewardsDetailsViewState.rewardsLevelProgressDialViewState);
    }

    public final long getActualRewardTier() {
        return this.actualRewardTier;
    }

    public final List<BannerItem> getBannerItems() {
        return this.bannerItems;
    }

    public final long getCurrentRewardTier() {
        return this.currentRewardTier;
    }

    public final ZonedDateTime getEarningDeadline() {
        return this.earningDeadline;
    }

    public final String getEarningWindowEndPrettyDate() {
        return this.earningWindowEndPrettyDate;
    }

    public final String getEarningWindowStartPrettyDate() {
        return this.earningWindowStartPrettyDate;
    }

    public final TierViewState getLastEarnedReward() {
        return this.lastEarnedReward;
    }

    public final ZonedDateTime getLastUpdatedDateTime() {
        return this.lastUpdatedDateTime;
    }

    public final Integer getNextTierIndex() {
        return this.nextTierIndex;
    }

    public final RewardMultiplierUtils.Multipliers getPointMultipliers() {
        return this.pointMultipliers;
    }

    public final int getPoints() {
        return this.points;
    }

    public final StringKey getPointsMultiplierMessageId() {
        return this.pointsMultiplierMessageId;
    }

    public final ZonedDateTime getRewardAvailability() {
        return this.rewardAvailability;
    }

    public final TierViewState getRewardToDisplay() {
        return this.rewardToDisplay;
    }

    public final RewardsHistoryViewState getRewardsHistoryViewState() {
        return this.rewardsHistoryViewState;
    }

    public final RewardsLevelProgressDialViewState getRewardsLevelProgressDialViewState() {
        return this.rewardsLevelProgressDialViewState;
    }

    public final RewardsMarketplaceViewState getRewardsMarketplaceViewState() {
        return this.rewardsMarketplaceViewState;
    }

    public final boolean getShowLearnMoreModal() {
        return this.showLearnMoreModal;
    }

    public final ProviderStanding.StandingBucket getStandingBucket() {
        return this.standingBucket;
    }

    public final List<TierViewState> getTierDefinitions() {
        return this.tierDefinitions;
    }

    public int hashCode() {
        int iM = B$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(Long.hashCode(this.currentRewardTier) * 31, 31, this.actualRewardTier), 31, this.tierDefinitions);
        ProviderStanding.StandingBucket standingBucket = this.standingBucket;
        int iM2 = F$$ExternalSyntheticOutline0.m(this.points, J$$ExternalSyntheticOutline0.m((iM + (standingBucket == null ? 0 : standingBucket.hashCode())) * 31, 31, this.isAtRisk), 31);
        RewardMultiplierUtils.Multipliers multipliers = this.pointMultipliers;
        int iHashCode = (iM2 + (multipliers == null ? 0 : multipliers.hashCode())) * 31;
        StringKey stringKey = this.pointsMultiplierMessageId;
        int iHashCode2 = (iHashCode + (stringKey == null ? 0 : stringKey.hashCode())) * 31;
        ZonedDateTime zonedDateTime = this.earningDeadline;
        int iHashCode3 = (iHashCode2 + (zonedDateTime == null ? 0 : zonedDateTime.hashCode())) * 31;
        ZonedDateTime zonedDateTime2 = this.rewardAvailability;
        int iHashCode4 = (iHashCode3 + (zonedDateTime2 == null ? 0 : zonedDateTime2.hashCode())) * 31;
        TierViewState tierViewState = this.rewardToDisplay;
        int iHashCode5 = (iHashCode4 + (tierViewState == null ? 0 : tierViewState.hashCode())) * 31;
        TierViewState tierViewState2 = this.lastEarnedReward;
        int iHashCode6 = (iHashCode5 + (tierViewState2 == null ? 0 : tierViewState2.hashCode())) * 31;
        Integer num = this.nextTierIndex;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        ZonedDateTime zonedDateTime3 = this.lastUpdatedDateTime;
        int iM3 = J$$ExternalSyntheticOutline0.m((iHashCode7 + (zonedDateTime3 == null ? 0 : zonedDateTime3.hashCode())) * 31, 31, this.showLearnMoreModal);
        RewardsHistoryViewState rewardsHistoryViewState = this.rewardsHistoryViewState;
        int iM4 = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iM3 + (rewardsHistoryViewState == null ? 0 : rewardsHistoryViewState.hashCode())) * 31, 31, this.earningWindowStartPrettyDate), 31, this.earningWindowEndPrettyDate);
        List<BannerItem> list = this.bannerItems;
        int iM5 = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((iM4 + (list == null ? 0 : list.hashCode())) * 31, 31, this.isRewardsMarketplaceEnabled), 31, this.isRewardsProgressDialEnabled), 31, this.isPreferredSchedulingDisabled);
        RewardsMarketplaceViewState rewardsMarketplaceViewState = this.rewardsMarketplaceViewState;
        int iHashCode8 = (iM5 + (rewardsMarketplaceViewState == null ? 0 : rewardsMarketplaceViewState.hashCode())) * 31;
        RewardsLevelProgressDialViewState rewardsLevelProgressDialViewState = this.rewardsLevelProgressDialViewState;
        return iHashCode8 + (rewardsLevelProgressDialViewState != null ? rewardsLevelProgressDialViewState.hashCode() : 0);
    }

    public final boolean isAtRisk() {
        return this.isAtRisk;
    }

    public final boolean isPreferredSchedulingDisabled() {
        return this.isPreferredSchedulingDisabled;
    }

    public final boolean isRewardsMarketplaceEnabled() {
        return this.isRewardsMarketplaceEnabled;
    }

    public final boolean isRewardsProgressDialEnabled() {
        return this.isRewardsProgressDialEnabled;
    }

    public String toString() {
        long j2 = this.currentRewardTier;
        long j3 = this.actualRewardTier;
        List<TierViewState> list = this.tierDefinitions;
        ProviderStanding.StandingBucket standingBucket = this.standingBucket;
        boolean z2 = this.isAtRisk;
        int i2 = this.points;
        RewardMultiplierUtils.Multipliers multipliers = this.pointMultipliers;
        StringKey stringKey = this.pointsMultiplierMessageId;
        ZonedDateTime zonedDateTime = this.earningDeadline;
        ZonedDateTime zonedDateTime2 = this.rewardAvailability;
        TierViewState tierViewState = this.rewardToDisplay;
        TierViewState tierViewState2 = this.lastEarnedReward;
        Integer num = this.nextTierIndex;
        ZonedDateTime zonedDateTime3 = this.lastUpdatedDateTime;
        boolean z3 = this.showLearnMoreModal;
        RewardsHistoryViewState rewardsHistoryViewState = this.rewardsHistoryViewState;
        String str = this.earningWindowStartPrettyDate;
        String str2 = this.earningWindowEndPrettyDate;
        List<BannerItem> list2 = this.bannerItems;
        boolean z4 = this.isRewardsMarketplaceEnabled;
        boolean z5 = this.isRewardsProgressDialEnabled;
        boolean z6 = this.isPreferredSchedulingDisabled;
        RewardsMarketplaceViewState rewardsMarketplaceViewState = this.rewardsMarketplaceViewState;
        RewardsLevelProgressDialViewState rewardsLevelProgressDialViewState = this.rewardsLevelProgressDialViewState;
        StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j2, "RewardsDetailsViewState(currentRewardTier=", ", actualRewardTier=");
        sbM.append(j3);
        sbM.append(", tierDefinitions=");
        sbM.append(list);
        sbM.append(", standingBucket=");
        sbM.append(standingBucket);
        sbM.append(", isAtRisk=");
        sbM.append(z2);
        sbM.append(", points=");
        sbM.append(i2);
        sbM.append(", pointMultipliers=");
        sbM.append(multipliers);
        sbM.append(", pointsMultiplierMessageId=");
        sbM.append(stringKey);
        sbM.append(", earningDeadline=");
        sbM.append(zonedDateTime);
        sbM.append(", rewardAvailability=");
        sbM.append(zonedDateTime2);
        sbM.append(", rewardToDisplay=");
        sbM.append(tierViewState);
        sbM.append(", lastEarnedReward=");
        sbM.append(tierViewState2);
        sbM.append(", nextTierIndex=");
        sbM.append(num);
        sbM.append(", lastUpdatedDateTime=");
        sbM.append(zonedDateTime3);
        sbM.append(", showLearnMoreModal=");
        sbM.append(z3);
        sbM.append(", rewardsHistoryViewState=");
        sbM.append(rewardsHistoryViewState);
        sbM.append(", earningWindowStartPrettyDate=");
        sbM.append(str);
        sbM.append(", earningWindowEndPrettyDate=");
        sbM.append(str2);
        sbM.append(", bannerItems=");
        sbM.append(list2);
        sbM.append(", isRewardsMarketplaceEnabled=");
        sbM.append(z4);
        sbM.append(", isRewardsProgressDialEnabled=");
        sbM.append(z5);
        sbM.append(", isPreferredSchedulingDisabled=");
        sbM.append(z6);
        sbM.append(", rewardsMarketplaceViewState=");
        sbM.append(rewardsMarketplaceViewState);
        sbM.append(", rewardsLevelProgressDialViewState=");
        sbM.append(rewardsLevelProgressDialViewState);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
