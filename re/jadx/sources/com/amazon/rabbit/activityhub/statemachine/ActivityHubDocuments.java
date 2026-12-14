package com.amazon.rabbit.activityhub.statemachine;

import a.G$$ExternalSyntheticOutline0;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.achievements.model.Achievement;
import com.amazon.rabbit.activityhub.achievements.model.DriverAchievementContent;
import com.amazon.rabbit.activityhub.objectives.LifetimeCompliments;
import com.amazon.rabbit.activityhub.promotions.model.DriverPromotionsContent;
import com.amazon.rabbit.activityhub.promotions.model.Promotion;
import com.amazon.rabbit.activityhub.promotionsV3.model.PromotionV3;
import com.amazon.rabbit.activityhub.rewards.model.BenefitProvidersMessage;
import com.amazon.rabbit.activityhub.rewards.model.DriverRewardsContent;
import com.amazon.rabbit.activityhub.rewards.model.RewardsInformation;
import com.amazon.rabbit.activityhub.rewards.model.marketplace.RewardsBenefitProvider;
import com.amazon.rabbit.activityhub.rewards.model.marketplace.RewardsMarketplaceContent;
import com.amazon.rabbit.activityhub.standings.model.DriverStandingContent;
import com.amazon.rabbit.activityhub.standings.model.OverallProviderStanding;
import com.amazon.rabbit.activityhub.standings.model.ProviderStanding;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityHubDocuments.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001Bï\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\b\u0010 \u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b#\u0010$J\u0010\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u000b\u0010T\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u000b\u0010X\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010!HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u000eHÆ\u0003J¢\u0002\u0010a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010bJ\u0014\u0010c\u001a\u00020\u00032\b\u0010d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010e\u001a\u00020?HÖ\u0081\u0004J\n\u0010f\u001a\u00020\u000eHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b\u0002\u0010%R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b\u0004\u0010%R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b\u0005\u0010%R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b\u0006\u0010%R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b\u0007\u0010%R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b\b\u0010%R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b\t\u0010%R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b\n\u0010%R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b\u000b\u0010%R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b\f\u0010%R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b\u000f\u0010%R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b\u0010\u0010%R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b\u0011\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\"\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b9\u0010(R\u0013\u0010:\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b;\u0010(R\u0013\u0010<\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b=\u0010(R\u0013\u0010>\u001a\u0004\u0018\u00010?8F¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0013\u0010B\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\bB\u0010%R\u0013\u0010C\u001a\u0004\u0018\u00010?8F¢\u0006\u0006\u001a\u0004\bD\u0010AR\u0013\u0010E\u001a\u0004\u0018\u00010?8F¢\u0006\u0006\u001a\u0004\bF\u0010AR\u0011\u0010G\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0011\u0010I\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bI\u0010H¨\u0006g"}, d2 = {"Lcom/amazon/rabbit/activityhub/statemachine/ActivityHubDocuments;", "", ActivityHubStateMachineSynchronizer.IS_REWARDS_ENABLED, "", ActivityHubStateMachineSynchronizer.IS_GREEN_DOT_ENABLED, "isPromotionsFeatureEnabled", ActivityHubStateMachineSynchronizer.IS_COMPLIMENTS_ENABLED, ActivityHubStateMachineSynchronizer.IS_ACHIEVEMENTS_ENABLED, ActivityHubStateMachineSynchronizer.IS_BADGES_MIGRATION_ENABLED, ActivityHubStateMachineSynchronizer.IS_REWARDS_MARKETPLACE_ENABLED, ActivityHubStateMachineSynchronizer.IS_REWARDS_PROGRESS_DIAL_ENABLED, ActivityHubStateMachineSynchronizer.IS_PREFERRED_SCHEDULING_DISABLED, ActivityHubStateMachineSynchronizer.IS_STANDINGS_CDF_ENABLED, ActivityHubStateMachineSynchronizer.CHALLENGESV2_TREATMENT, "", ActivityHubStateMachineSynchronizer.IS_SHARE_BUTTON_ENABLED, ActivityHubStateMachineSynchronizer.IS_STANDINGS_RECORD_KEEPING_ENABLED, "isIssueCenterEnabled", "standingsDocument", "Lcom/amazon/rabbit/activityhub/standings/model/DriverStandingContent;", "achievementsDocument", "Lcom/amazon/rabbit/activityhub/achievements/model/DriverAchievementContent;", "rewardsDocument", "Lcom/amazon/rabbit/activityhub/rewards/model/DriverRewardsContent;", "benefitProviders", "Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProvidersMessage;", "rewardsMarketplace", "Lcom/amazon/rabbit/activityhub/rewards/model/marketplace/RewardsMarketplaceContent;", "promotionsDocument", "Lcom/amazon/rabbit/activityhub/promotions/model/Promotion;", "promotionsDocumentV2", "Lcom/amazon/rabbit/activityhub/promotions/model/DriverPromotionsContent;", "lifetimeCompliments", "Lcom/amazon/rabbit/activityhub/objectives/LifetimeCompliments;", "countryCode", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/amazon/rabbit/activityhub/standings/model/DriverStandingContent;Lcom/amazon/rabbit/activityhub/achievements/model/DriverAchievementContent;Lcom/amazon/rabbit/activityhub/rewards/model/DriverRewardsContent;Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProvidersMessage;Lcom/amazon/rabbit/activityhub/rewards/model/marketplace/RewardsMarketplaceContent;Lcom/amazon/rabbit/activityhub/promotions/model/Promotion;Lcom/amazon/rabbit/activityhub/promotions/model/DriverPromotionsContent;Lcom/amazon/rabbit/activityhub/objectives/LifetimeCompliments;Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getChallengesV2Treatment", "()Ljava/lang/String;", "getStandingsDocument", "()Lcom/amazon/rabbit/activityhub/standings/model/DriverStandingContent;", "getAchievementsDocument", "()Lcom/amazon/rabbit/activityhub/achievements/model/DriverAchievementContent;", "getRewardsDocument", "()Lcom/amazon/rabbit/activityhub/rewards/model/DriverRewardsContent;", "getBenefitProviders", "()Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProvidersMessage;", "getRewardsMarketplace", "()Lcom/amazon/rabbit/activityhub/rewards/model/marketplace/RewardsMarketplaceContent;", "getPromotionsDocument", "()Lcom/amazon/rabbit/activityhub/promotions/model/Promotion;", "getPromotionsDocumentV2", "()Lcom/amazon/rabbit/activityhub/promotions/model/DriverPromotionsContent;", "getLifetimeCompliments", "()Lcom/amazon/rabbit/activityhub/objectives/LifetimeCompliments;", "getCountryCode", "standingBucketName", "getStandingBucketName", "currentRewardsTier", "getCurrentRewardsTier", "completedAchievementsCount", "", "getCompletedAchievementsCount", "()Ljava/lang/Integer;", "isEnrolledAnyBenefitProgram", "numberOfEnrolledBenefitsProviders", "getNumberOfEnrolledBenefitsProviders", "promotionsCount", "getPromotionsCount", "isChallengesV2Enabled", "()Z", "isChallengesV2T2FeatureEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/amazon/rabbit/activityhub/standings/model/DriverStandingContent;Lcom/amazon/rabbit/activityhub/achievements/model/DriverAchievementContent;Lcom/amazon/rabbit/activityhub/rewards/model/DriverRewardsContent;Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProvidersMessage;Lcom/amazon/rabbit/activityhub/rewards/model/marketplace/RewardsMarketplaceContent;Lcom/amazon/rabbit/activityhub/promotions/model/Promotion;Lcom/amazon/rabbit/activityhub/promotions/model/DriverPromotionsContent;Lcom/amazon/rabbit/activityhub/objectives/LifetimeCompliments;Ljava/lang/String;)Lcom/amazon/rabbit/activityhub/statemachine/ActivityHubDocuments;", "equals", "other", "hashCode", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ActivityHubDocuments {
    public static final int $stable = 8;
    private final DriverAchievementContent achievementsDocument;
    private final BenefitProvidersMessage benefitProviders;
    private final String challengesV2Treatment;
    private final String countryCode;
    private final Boolean isAchievementsEnabled;
    private final Boolean isBadgesMigrationEnabled;
    private final Boolean isComplimentsEnabled;
    private final Boolean isGreenDotEnabled;
    private final Boolean isIssueCenterEnabled;
    private final Boolean isPreferredSchedulingDisabled;
    private final Boolean isPromotionsFeatureEnabled;
    private final Boolean isRewardsEnabled;
    private final Boolean isRewardsMarketplaceEnabled;
    private final Boolean isRewardsProgressDialEnabled;
    private final Boolean isShareButtonEnabled;
    private final Boolean isStandingsCDFEnabled;
    private final Boolean isStandingsRecordKeepingEnabled;
    private final LifetimeCompliments lifetimeCompliments;
    private final Promotion promotionsDocument;
    private final DriverPromotionsContent promotionsDocumentV2;
    private final DriverRewardsContent rewardsDocument;
    private final RewardsMarketplaceContent rewardsMarketplace;
    private final DriverStandingContent standingsDocument;

    public ActivityHubDocuments(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, String str, Boolean bool11, Boolean bool12, Boolean bool13, DriverStandingContent driverStandingContent, DriverAchievementContent driverAchievementContent, DriverRewardsContent driverRewardsContent, BenefitProvidersMessage benefitProvidersMessage, RewardsMarketplaceContent rewardsMarketplaceContent, Promotion promotion, DriverPromotionsContent driverPromotionsContent, LifetimeCompliments lifetimeCompliments, String str2) {
        this.isRewardsEnabled = bool;
        this.isGreenDotEnabled = bool2;
        this.isPromotionsFeatureEnabled = bool3;
        this.isComplimentsEnabled = bool4;
        this.isAchievementsEnabled = bool5;
        this.isBadgesMigrationEnabled = bool6;
        this.isRewardsMarketplaceEnabled = bool7;
        this.isRewardsProgressDialEnabled = bool8;
        this.isPreferredSchedulingDisabled = bool9;
        this.isStandingsCDFEnabled = bool10;
        this.challengesV2Treatment = str;
        this.isShareButtonEnabled = bool11;
        this.isStandingsRecordKeepingEnabled = bool12;
        this.isIssueCenterEnabled = bool13;
        this.standingsDocument = driverStandingContent;
        this.achievementsDocument = driverAchievementContent;
        this.rewardsDocument = driverRewardsContent;
        this.benefitProviders = benefitProvidersMessage;
        this.rewardsMarketplace = rewardsMarketplaceContent;
        this.promotionsDocument = promotion;
        this.promotionsDocumentV2 = driverPromotionsContent;
        this.lifetimeCompliments = lifetimeCompliments;
        this.countryCode = str2;
    }

    public /* synthetic */ ActivityHubDocuments(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, String str, Boolean bool11, Boolean bool12, Boolean bool13, DriverStandingContent driverStandingContent, DriverAchievementContent driverAchievementContent, DriverRewardsContent driverRewardsContent, BenefitProvidersMessage benefitProvidersMessage, RewardsMarketplaceContent rewardsMarketplaceContent, Promotion promotion, DriverPromotionsContent driverPromotionsContent, LifetimeCompliments lifetimeCompliments, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, bool2, bool3, bool4, bool5, bool6, bool7, bool8, bool9, bool10, str, bool11, bool12, bool13, driverStandingContent, driverAchievementContent, driverRewardsContent, benefitProvidersMessage, rewardsMarketplaceContent, promotion, driverPromotionsContent, lifetimeCompliments, (i2 & 4194304) != 0 ? null : str2);
    }

    public static /* synthetic */ ActivityHubDocuments copy$default(ActivityHubDocuments activityHubDocuments, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, String str, Boolean bool11, Boolean bool12, Boolean bool13, DriverStandingContent driverStandingContent, DriverAchievementContent driverAchievementContent, DriverRewardsContent driverRewardsContent, BenefitProvidersMessage benefitProvidersMessage, RewardsMarketplaceContent rewardsMarketplaceContent, Promotion promotion, DriverPromotionsContent driverPromotionsContent, LifetimeCompliments lifetimeCompliments, String str2, int i2, Object obj) {
        String str3;
        LifetimeCompliments lifetimeCompliments2;
        Boolean bool14 = (i2 & 1) != 0 ? activityHubDocuments.isRewardsEnabled : bool;
        Boolean bool15 = (i2 & 2) != 0 ? activityHubDocuments.isGreenDotEnabled : bool2;
        Boolean bool16 = (i2 & 4) != 0 ? activityHubDocuments.isPromotionsFeatureEnabled : bool3;
        Boolean bool17 = (i2 & 8) != 0 ? activityHubDocuments.isComplimentsEnabled : bool4;
        Boolean bool18 = (i2 & 16) != 0 ? activityHubDocuments.isAchievementsEnabled : bool5;
        Boolean bool19 = (i2 & 32) != 0 ? activityHubDocuments.isBadgesMigrationEnabled : bool6;
        Boolean bool20 = (i2 & 64) != 0 ? activityHubDocuments.isRewardsMarketplaceEnabled : bool7;
        Boolean bool21 = (i2 & 128) != 0 ? activityHubDocuments.isRewardsProgressDialEnabled : bool8;
        Boolean bool22 = (i2 & 256) != 0 ? activityHubDocuments.isPreferredSchedulingDisabled : bool9;
        Boolean bool23 = (i2 & 512) != 0 ? activityHubDocuments.isStandingsCDFEnabled : bool10;
        String str4 = (i2 & 1024) != 0 ? activityHubDocuments.challengesV2Treatment : str;
        Boolean bool24 = (i2 & 2048) != 0 ? activityHubDocuments.isShareButtonEnabled : bool11;
        Boolean bool25 = (i2 & 4096) != 0 ? activityHubDocuments.isStandingsRecordKeepingEnabled : bool12;
        Boolean bool26 = (i2 & 8192) != 0 ? activityHubDocuments.isIssueCenterEnabled : bool13;
        Boolean bool27 = bool14;
        DriverStandingContent driverStandingContent2 = (i2 & 16384) != 0 ? activityHubDocuments.standingsDocument : driverStandingContent;
        DriverAchievementContent driverAchievementContent2 = (i2 & 32768) != 0 ? activityHubDocuments.achievementsDocument : driverAchievementContent;
        DriverRewardsContent driverRewardsContent2 = (i2 & 65536) != 0 ? activityHubDocuments.rewardsDocument : driverRewardsContent;
        BenefitProvidersMessage benefitProvidersMessage2 = (i2 & 131072) != 0 ? activityHubDocuments.benefitProviders : benefitProvidersMessage;
        RewardsMarketplaceContent rewardsMarketplaceContent2 = (i2 & 262144) != 0 ? activityHubDocuments.rewardsMarketplace : rewardsMarketplaceContent;
        Promotion promotion2 = (i2 & 524288) != 0 ? activityHubDocuments.promotionsDocument : promotion;
        DriverPromotionsContent driverPromotionsContent2 = (i2 & 1048576) != 0 ? activityHubDocuments.promotionsDocumentV2 : driverPromotionsContent;
        LifetimeCompliments lifetimeCompliments3 = (i2 & 2097152) != 0 ? activityHubDocuments.lifetimeCompliments : lifetimeCompliments;
        if ((i2 & 4194304) != 0) {
            lifetimeCompliments2 = lifetimeCompliments3;
            str3 = activityHubDocuments.countryCode;
        } else {
            str3 = str2;
            lifetimeCompliments2 = lifetimeCompliments3;
        }
        return activityHubDocuments.copy(bool27, bool15, bool16, bool17, bool18, bool19, bool20, bool21, bool22, bool23, str4, bool24, bool25, bool26, driverStandingContent2, driverAchievementContent2, driverRewardsContent2, benefitProvidersMessage2, rewardsMarketplaceContent2, promotion2, driverPromotionsContent2, lifetimeCompliments2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsRewardsEnabled() {
        return this.isRewardsEnabled;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getIsStandingsCDFEnabled() {
        return this.isStandingsCDFEnabled;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getChallengesV2Treatment() {
        return this.challengesV2Treatment;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getIsShareButtonEnabled() {
        return this.isShareButtonEnabled;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getIsStandingsRecordKeepingEnabled() {
        return this.isStandingsRecordKeepingEnabled;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getIsIssueCenterEnabled() {
        return this.isIssueCenterEnabled;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final DriverStandingContent getStandingsDocument() {
        return this.standingsDocument;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final DriverAchievementContent getAchievementsDocument() {
        return this.achievementsDocument;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final DriverRewardsContent getRewardsDocument() {
        return this.rewardsDocument;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final BenefitProvidersMessage getBenefitProviders() {
        return this.benefitProviders;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final RewardsMarketplaceContent getRewardsMarketplace() {
        return this.rewardsMarketplace;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsGreenDotEnabled() {
        return this.isGreenDotEnabled;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Promotion getPromotionsDocument() {
        return this.promotionsDocument;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final DriverPromotionsContent getPromotionsDocumentV2() {
        return this.promotionsDocumentV2;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final LifetimeCompliments getLifetimeCompliments() {
        return this.lifetimeCompliments;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsPromotionsFeatureEnabled() {
        return this.isPromotionsFeatureEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsComplimentsEnabled() {
        return this.isComplimentsEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsAchievementsEnabled() {
        return this.isAchievementsEnabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsBadgesMigrationEnabled() {
        return this.isBadgesMigrationEnabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsRewardsMarketplaceEnabled() {
        return this.isRewardsMarketplaceEnabled;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getIsRewardsProgressDialEnabled() {
        return this.isRewardsProgressDialEnabled;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIsPreferredSchedulingDisabled() {
        return this.isPreferredSchedulingDisabled;
    }

    public final ActivityHubDocuments copy(Boolean isRewardsEnabled, Boolean isGreenDotEnabled, Boolean isPromotionsFeatureEnabled, Boolean isComplimentsEnabled, Boolean isAchievementsEnabled, Boolean isBadgesMigrationEnabled, Boolean isRewardsMarketplaceEnabled, Boolean isRewardsProgressDialEnabled, Boolean isPreferredSchedulingDisabled, Boolean isStandingsCDFEnabled, String challengesV2Treatment, Boolean isShareButtonEnabled, Boolean isStandingsRecordKeepingEnabled, Boolean isIssueCenterEnabled, DriverStandingContent standingsDocument, DriverAchievementContent achievementsDocument, DriverRewardsContent rewardsDocument, BenefitProvidersMessage benefitProviders, RewardsMarketplaceContent rewardsMarketplace, Promotion promotionsDocument, DriverPromotionsContent promotionsDocumentV2, LifetimeCompliments lifetimeCompliments, String countryCode) {
        return new ActivityHubDocuments(isRewardsEnabled, isGreenDotEnabled, isPromotionsFeatureEnabled, isComplimentsEnabled, isAchievementsEnabled, isBadgesMigrationEnabled, isRewardsMarketplaceEnabled, isRewardsProgressDialEnabled, isPreferredSchedulingDisabled, isStandingsCDFEnabled, challengesV2Treatment, isShareButtonEnabled, isStandingsRecordKeepingEnabled, isIssueCenterEnabled, standingsDocument, achievementsDocument, rewardsDocument, benefitProviders, rewardsMarketplace, promotionsDocument, promotionsDocumentV2, lifetimeCompliments, countryCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityHubDocuments)) {
            return false;
        }
        ActivityHubDocuments activityHubDocuments = (ActivityHubDocuments) other;
        return Intrinsics.areEqual(this.isRewardsEnabled, activityHubDocuments.isRewardsEnabled) && Intrinsics.areEqual(this.isGreenDotEnabled, activityHubDocuments.isGreenDotEnabled) && Intrinsics.areEqual(this.isPromotionsFeatureEnabled, activityHubDocuments.isPromotionsFeatureEnabled) && Intrinsics.areEqual(this.isComplimentsEnabled, activityHubDocuments.isComplimentsEnabled) && Intrinsics.areEqual(this.isAchievementsEnabled, activityHubDocuments.isAchievementsEnabled) && Intrinsics.areEqual(this.isBadgesMigrationEnabled, activityHubDocuments.isBadgesMigrationEnabled) && Intrinsics.areEqual(this.isRewardsMarketplaceEnabled, activityHubDocuments.isRewardsMarketplaceEnabled) && Intrinsics.areEqual(this.isRewardsProgressDialEnabled, activityHubDocuments.isRewardsProgressDialEnabled) && Intrinsics.areEqual(this.isPreferredSchedulingDisabled, activityHubDocuments.isPreferredSchedulingDisabled) && Intrinsics.areEqual(this.isStandingsCDFEnabled, activityHubDocuments.isStandingsCDFEnabled) && Intrinsics.areEqual(this.challengesV2Treatment, activityHubDocuments.challengesV2Treatment) && Intrinsics.areEqual(this.isShareButtonEnabled, activityHubDocuments.isShareButtonEnabled) && Intrinsics.areEqual(this.isStandingsRecordKeepingEnabled, activityHubDocuments.isStandingsRecordKeepingEnabled) && Intrinsics.areEqual(this.isIssueCenterEnabled, activityHubDocuments.isIssueCenterEnabled) && Intrinsics.areEqual(this.standingsDocument, activityHubDocuments.standingsDocument) && Intrinsics.areEqual(this.achievementsDocument, activityHubDocuments.achievementsDocument) && Intrinsics.areEqual(this.rewardsDocument, activityHubDocuments.rewardsDocument) && Intrinsics.areEqual(this.benefitProviders, activityHubDocuments.benefitProviders) && Intrinsics.areEqual(this.rewardsMarketplace, activityHubDocuments.rewardsMarketplace) && Intrinsics.areEqual(this.promotionsDocument, activityHubDocuments.promotionsDocument) && Intrinsics.areEqual(this.promotionsDocumentV2, activityHubDocuments.promotionsDocumentV2) && Intrinsics.areEqual(this.lifetimeCompliments, activityHubDocuments.lifetimeCompliments) && Intrinsics.areEqual(this.countryCode, activityHubDocuments.countryCode);
    }

    public final DriverAchievementContent getAchievementsDocument() {
        return this.achievementsDocument;
    }

    public final BenefitProvidersMessage getBenefitProviders() {
        return this.benefitProviders;
    }

    public final String getChallengesV2Treatment() {
        return this.challengesV2Treatment;
    }

    public final Integer getCompletedAchievementsCount() {
        Map<String, List<Achievement>> achievements;
        List<Achievement> list;
        DriverAchievementContent driverAchievementContent = this.achievementsDocument;
        if (driverAchievementContent == null || (achievements = driverAchievementContent.getAchievements()) == null || (list = achievements.get("COMPLETED")) == null) {
            return null;
        }
        return Integer.valueOf(list.size());
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getCurrentRewardsTier() {
        RewardsInformation rewardsInformation;
        DriverRewardsContent driverRewardsContent = this.rewardsDocument;
        if (driverRewardsContent == null || (rewardsInformation = driverRewardsContent.getRewardsInformation()) == null) {
            return null;
        }
        return rewardsInformation.getActualRewardTier();
    }

    public final LifetimeCompliments getLifetimeCompliments() {
        return this.lifetimeCompliments;
    }

    public final Integer getNumberOfEnrolledBenefitsProviders() {
        List<RewardsBenefitProvider> benefitProviders;
        RewardsMarketplaceContent rewardsMarketplaceContent = this.rewardsMarketplace;
        if (rewardsMarketplaceContent == null || (benefitProviders = rewardsMarketplaceContent.getBenefitProviders()) == null) {
            return null;
        }
        List<RewardsBenefitProvider> list = benefitProviders;
        int i2 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((RewardsBenefitProvider) it.next()).getEnrolled(), Boolean.TRUE) && (i2 = i2 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return Integer.valueOf(i2);
    }

    public final Integer getPromotionsCount() {
        List<PromotionV3> promotionsV3;
        DriverPromotionsContent driverPromotionsContent = this.promotionsDocumentV2;
        if (driverPromotionsContent == null || (promotionsV3 = driverPromotionsContent.getPromotionsV3()) == null) {
            return null;
        }
        return Integer.valueOf(promotionsV3.size());
    }

    public final Promotion getPromotionsDocument() {
        return this.promotionsDocument;
    }

    public final DriverPromotionsContent getPromotionsDocumentV2() {
        return this.promotionsDocumentV2;
    }

    public final DriverRewardsContent getRewardsDocument() {
        return this.rewardsDocument;
    }

    public final RewardsMarketplaceContent getRewardsMarketplace() {
        return this.rewardsMarketplace;
    }

    public final String getStandingBucketName() {
        OverallProviderStanding overallProviderStanding;
        ProviderStanding overallStanding;
        ProviderStanding.StandingBucket standingBucket;
        DriverStandingContent driverStandingContent = this.standingsDocument;
        if (driverStandingContent == null || (overallProviderStanding = driverStandingContent.getOverallProviderStanding()) == null || (overallStanding = overallProviderStanding.getOverallStanding()) == null || (standingBucket = overallStanding.getStandingBucket()) == null) {
            return null;
        }
        return standingBucket.name();
    }

    public final DriverStandingContent getStandingsDocument() {
        return this.standingsDocument;
    }

    public int hashCode() {
        Boolean bool = this.isRewardsEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isGreenDotEnabled;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isPromotionsFeatureEnabled;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isComplimentsEnabled;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.isAchievementsEnabled;
        int iHashCode5 = (iHashCode4 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.isBadgesMigrationEnabled;
        int iHashCode6 = (iHashCode5 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.isRewardsMarketplaceEnabled;
        int iHashCode7 = (iHashCode6 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.isRewardsProgressDialEnabled;
        int iHashCode8 = (iHashCode7 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Boolean bool9 = this.isPreferredSchedulingDisabled;
        int iHashCode9 = (iHashCode8 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        Boolean bool10 = this.isStandingsCDFEnabled;
        int iHashCode10 = (iHashCode9 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
        String str = this.challengesV2Treatment;
        int iHashCode11 = (iHashCode10 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool11 = this.isShareButtonEnabled;
        int iHashCode12 = (iHashCode11 + (bool11 == null ? 0 : bool11.hashCode())) * 31;
        Boolean bool12 = this.isStandingsRecordKeepingEnabled;
        int iHashCode13 = (iHashCode12 + (bool12 == null ? 0 : bool12.hashCode())) * 31;
        Boolean bool13 = this.isIssueCenterEnabled;
        int iHashCode14 = (iHashCode13 + (bool13 == null ? 0 : bool13.hashCode())) * 31;
        DriverStandingContent driverStandingContent = this.standingsDocument;
        int iHashCode15 = (iHashCode14 + (driverStandingContent == null ? 0 : driverStandingContent.hashCode())) * 31;
        DriverAchievementContent driverAchievementContent = this.achievementsDocument;
        int iHashCode16 = (iHashCode15 + (driverAchievementContent == null ? 0 : driverAchievementContent.hashCode())) * 31;
        DriverRewardsContent driverRewardsContent = this.rewardsDocument;
        int iHashCode17 = (iHashCode16 + (driverRewardsContent == null ? 0 : driverRewardsContent.hashCode())) * 31;
        BenefitProvidersMessage benefitProvidersMessage = this.benefitProviders;
        int iHashCode18 = (iHashCode17 + (benefitProvidersMessage == null ? 0 : benefitProvidersMessage.hashCode())) * 31;
        RewardsMarketplaceContent rewardsMarketplaceContent = this.rewardsMarketplace;
        int iHashCode19 = (iHashCode18 + (rewardsMarketplaceContent == null ? 0 : rewardsMarketplaceContent.hashCode())) * 31;
        Promotion promotion = this.promotionsDocument;
        int iHashCode20 = (iHashCode19 + (promotion == null ? 0 : promotion.hashCode())) * 31;
        DriverPromotionsContent driverPromotionsContent = this.promotionsDocumentV2;
        int iHashCode21 = (iHashCode20 + (driverPromotionsContent == null ? 0 : driverPromotionsContent.hashCode())) * 31;
        LifetimeCompliments lifetimeCompliments = this.lifetimeCompliments;
        int iHashCode22 = (iHashCode21 + (lifetimeCompliments == null ? 0 : lifetimeCompliments.hashCode())) * 31;
        String str2 = this.countryCode;
        return iHashCode22 + (str2 != null ? str2.hashCode() : 0);
    }

    public final Boolean isAchievementsEnabled() {
        return this.isAchievementsEnabled;
    }

    public final Boolean isBadgesMigrationEnabled() {
        return this.isBadgesMigrationEnabled;
    }

    public final boolean isChallengesV2Enabled() {
        return Intrinsics.areEqual(this.challengesV2Treatment, "T1") || Intrinsics.areEqual(this.challengesV2Treatment, "T2");
    }

    public final boolean isChallengesV2T2FeatureEnabled() {
        return Intrinsics.areEqual(this.challengesV2Treatment, "T2");
    }

    public final Boolean isComplimentsEnabled() {
        return this.isComplimentsEnabled;
    }

    public final Boolean isEnrolledAnyBenefitProgram() {
        DriverRewardsContent driverRewardsContent = this.rewardsDocument;
        if (driverRewardsContent != null) {
            return Boolean.valueOf(driverRewardsContent.isEnrolledAnyBenefitProgram());
        }
        return null;
    }

    public final Boolean isGreenDotEnabled() {
        return this.isGreenDotEnabled;
    }

    public final Boolean isIssueCenterEnabled() {
        return this.isIssueCenterEnabled;
    }

    public final Boolean isPreferredSchedulingDisabled() {
        return this.isPreferredSchedulingDisabled;
    }

    public final Boolean isPromotionsFeatureEnabled() {
        return this.isPromotionsFeatureEnabled;
    }

    public final Boolean isRewardsEnabled() {
        return this.isRewardsEnabled;
    }

    public final Boolean isRewardsMarketplaceEnabled() {
        return this.isRewardsMarketplaceEnabled;
    }

    public final Boolean isRewardsProgressDialEnabled() {
        return this.isRewardsProgressDialEnabled;
    }

    public final Boolean isShareButtonEnabled() {
        return this.isShareButtonEnabled;
    }

    public final Boolean isStandingsCDFEnabled() {
        return this.isStandingsCDFEnabled;
    }

    public final Boolean isStandingsRecordKeepingEnabled() {
        return this.isStandingsRecordKeepingEnabled;
    }

    public String toString() {
        Boolean bool = this.isRewardsEnabled;
        Boolean bool2 = this.isGreenDotEnabled;
        Boolean bool3 = this.isPromotionsFeatureEnabled;
        Boolean bool4 = this.isComplimentsEnabled;
        Boolean bool5 = this.isAchievementsEnabled;
        Boolean bool6 = this.isBadgesMigrationEnabled;
        Boolean bool7 = this.isRewardsMarketplaceEnabled;
        Boolean bool8 = this.isRewardsProgressDialEnabled;
        Boolean bool9 = this.isPreferredSchedulingDisabled;
        Boolean bool10 = this.isStandingsCDFEnabled;
        String str = this.challengesV2Treatment;
        Boolean bool11 = this.isShareButtonEnabled;
        Boolean bool12 = this.isStandingsRecordKeepingEnabled;
        Boolean bool13 = this.isIssueCenterEnabled;
        DriverStandingContent driverStandingContent = this.standingsDocument;
        DriverAchievementContent driverAchievementContent = this.achievementsDocument;
        DriverRewardsContent driverRewardsContent = this.rewardsDocument;
        BenefitProvidersMessage benefitProvidersMessage = this.benefitProviders;
        RewardsMarketplaceContent rewardsMarketplaceContent = this.rewardsMarketplace;
        Promotion promotion = this.promotionsDocument;
        DriverPromotionsContent driverPromotionsContent = this.promotionsDocumentV2;
        LifetimeCompliments lifetimeCompliments = this.lifetimeCompliments;
        String str2 = this.countryCode;
        StringBuilder sb = new StringBuilder("ActivityHubDocuments(isRewardsEnabled=");
        sb.append(bool);
        sb.append(", isGreenDotEnabled=");
        sb.append(bool2);
        sb.append(", isPromotionsFeatureEnabled=");
        BackEventCompat$$ExternalSyntheticOutline3.m(sb, bool3, ", isComplimentsEnabled=", bool4, ", isAchievementsEnabled=");
        BackEventCompat$$ExternalSyntheticOutline3.m(sb, bool5, ", isBadgesMigrationEnabled=", bool6, ", isRewardsMarketplaceEnabled=");
        BackEventCompat$$ExternalSyntheticOutline3.m(sb, bool7, ", isRewardsProgressDialEnabled=", bool8, ", isPreferredSchedulingDisabled=");
        BackEventCompat$$ExternalSyntheticOutline3.m(sb, bool9, ", isStandingsCDFEnabled=", bool10, ", challengesV2Treatment=");
        DoubleList$$ExternalSyntheticOutline0.m(bool11, str, ", isShareButtonEnabled=", ", isStandingsRecordKeepingEnabled=", sb);
        BackEventCompat$$ExternalSyntheticOutline3.m(sb, bool12, ", isIssueCenterEnabled=", bool13, ", standingsDocument=");
        sb.append(driverStandingContent);
        sb.append(", achievementsDocument=");
        sb.append(driverAchievementContent);
        sb.append(", rewardsDocument=");
        sb.append(driverRewardsContent);
        sb.append(", benefitProviders=");
        sb.append(benefitProvidersMessage);
        sb.append(", rewardsMarketplace=");
        sb.append(rewardsMarketplaceContent);
        sb.append(", promotionsDocument=");
        sb.append(promotion);
        sb.append(", promotionsDocumentV2=");
        sb.append(driverPromotionsContent);
        sb.append(", lifetimeCompliments=");
        sb.append(lifetimeCompliments);
        sb.append(", countryCode=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
