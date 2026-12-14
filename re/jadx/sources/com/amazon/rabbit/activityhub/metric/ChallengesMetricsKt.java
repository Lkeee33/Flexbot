package com.amazon.rabbit.activityhub.metric;

import com.amazon.rabbit.activityhub.challenges.ChallengesCellType;
import com.amazon.rabbit.activityhub.promotions.model.DriverPromotionsContent;
import com.amazon.rabbit.lapin.metric.LapinMetricKt;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChallengesMetrics.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\"\u0018\u0010\u0005\u001a\u00020\u0006*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u0018\u0010\n\u001a\u00020\u0006*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"hasActivePromotionsMetric", "", "Lcom/amazon/rabbit/activityhub/promotions/model/DriverPromotionsContent;", "now", "Ljava/time/ZonedDateTime;", "achievementUiElement", "Lcom/amazon/rabbit/activityhub/metric/YdbUiElement;", "Lcom/amazon/rabbit/activityhub/challenges/ChallengesCellType;", "getAchievementUiElement", "(Lcom/amazon/rabbit/activityhub/challenges/ChallengesCellType;)Lcom/amazon/rabbit/activityhub/metric/YdbUiElement;", "promotionUiElement", "getPromotionUiElement", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ChallengesMetricsKt {

    /* JADX INFO: compiled from: ChallengesMetrics.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChallengesCellType.values().length];
            try {
                iArr[ChallengesCellType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChallengesCellType.HISTORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final YdbUiElement getAchievementUiElement(ChallengesCellType challengesCellType) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[challengesCellType.ordinal()];
        if (i2 == 1) {
            return YdbUiElement.CHALLENGES_ACHIEVEMENT_CELL;
        }
        if (i2 == 2) {
            return YdbUiElement.CHALLENGES_HISTORY_ACHIEVEMENT_CELL;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final YdbUiElement getPromotionUiElement(ChallengesCellType challengesCellType) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[challengesCellType.ordinal()];
        if (i2 == 1) {
            return YdbUiElement.CHALLENGES_PROMOTION_CELL;
        }
        if (i2 == 2) {
            return YdbUiElement.CHALLENGES_HISTORY_PROMOTION_CELL;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String hasActivePromotionsMetric(DriverPromotionsContent driverPromotionsContent, ZonedDateTime now) {
        Intrinsics.checkNotNullParameter(driverPromotionsContent, "<this>");
        Intrinsics.checkNotNullParameter(now, "now");
        return LapinMetricKt.getMetricValue(driverPromotionsContent.hasInProgressPromotion(now));
    }
}
