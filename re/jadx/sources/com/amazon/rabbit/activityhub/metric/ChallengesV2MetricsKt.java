package com.amazon.rabbit.activityhub.metric;

import com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2CellType;
import com.amazon.rabbit.activityhub.promotions.model.DriverPromotionsContent;
import com.amazon.rabbit.lapin.metric.LapinMetricKt;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChallengesV2Metrics.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\"\u0018\u0010\u0005\u001a\u00020\u0006*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u0018\u0010\n\u001a\u00020\u0006*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"hasActivePromotionsV3Metric", "", "Lcom/amazon/rabbit/activityhub/promotions/model/DriverPromotionsContent;", "now", "Ljava/time/ZonedDateTime;", "achievementUiElement", "Lcom/amazon/rabbit/activityhub/metric/YdbUiElement;", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2CellType;", "getAchievementUiElement", "(Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2CellType;)Lcom/amazon/rabbit/activityhub/metric/YdbUiElement;", "promotionUiElement", "getPromotionUiElement", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ChallengesV2MetricsKt {

    /* JADX INFO: compiled from: ChallengesV2Metrics.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChallengesV2CellType.values().length];
            try {
                iArr[ChallengesV2CellType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChallengesV2CellType.HISTORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final YdbUiElement getAchievementUiElement(ChallengesV2CellType challengesV2CellType) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[challengesV2CellType.ordinal()];
        if (i2 == 1) {
            return YdbUiElement.CHALLENGES_V2_ACHIEVEMENT_CELL;
        }
        if (i2 == 2) {
            return YdbUiElement.CHALLENGES_V2_HISTORY_ACHIEVEMENT_CELL;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final YdbUiElement getPromotionUiElement(ChallengesV2CellType challengesV2CellType) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[challengesV2CellType.ordinal()];
        if (i2 == 1) {
            return YdbUiElement.CHALLENGES_V2_PROMOTION_CELL;
        }
        if (i2 == 2) {
            return YdbUiElement.CHALLENGES_V2_HISTORY_PROMOTION_CELL;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String hasActivePromotionsV3Metric(DriverPromotionsContent driverPromotionsContent, ZonedDateTime now) {
        Intrinsics.checkNotNullParameter(driverPromotionsContent, "<this>");
        Intrinsics.checkNotNullParameter(now, "now");
        return LapinMetricKt.getMetricValue(driverPromotionsContent.hasInProgressPromotionV3(now));
    }
}
