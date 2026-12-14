package com.amazon.rabbit.activityhub.objectives;

import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.activityhub.achievements.gateway.BadgeGateway;
import com.amazon.rabbit.activityhub.challengesV2.widget.PromotionMilestoneStatus;
import com.amazon.rabbit.activityhub.network.DynamicContentUrlProvider;
import com.amazon.rabbit.activityhub.presentation.view.milestoneprogress.MilestonesProgressBarDisplayMode;
import com.amazon.rabbit.activityhub.presentation.view.milestoneprogress.MilestonesProgressBarSegmentViewState;
import com.amazon.rabbit.activityhub.presentation.view.milestoneprogress.MilestonesProgressBarViewState;
import com.amazon.rabbit.activityhub.standingsV3.model.DisplayOrientation;
import com.amazon.rabbit.lapin.stringservice.StringService;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BadgedObjective.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH&J\u0018\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0018\u0010 \u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH&J\u001a\u0010!\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH&J\u0018\u0010\"\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH&J \u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0003H&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&J\n\u0010)\u001a\u0004\u0018\u00010*H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006+À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/activityhub/objectives/BadgedObjective;", "", "id", "", "getId", "()Ljava/lang/String;", "objectiveType", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "getObjectiveType", "()Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "lastUpdatedDateTime", "Ljava/time/ZonedDateTime;", "getLastUpdatedDateTime", "()Ljava/time/ZonedDateTime;", "progress", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveProgress;", "getProgress", "()Lcom/amazon/rabbit/activityhub/objectives/ObjectiveProgress;", "progressType", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveProgressType;", "getProgressType", "()Lcom/amazon/rabbit/activityhub/objectives/ObjectiveProgressType;", "status", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveStatus;", "getStatus", "()Lcom/amazon/rabbit/activityhub/objectives/ObjectiveStatus;", "getTitle", "stringService", "Lcom/amazon/rabbit/lapin/stringservice/StringService;", "badgeGateway", "Lcom/amazon/rabbit/activityhub/achievements/gateway/BadgeGateway;", "getDetailedTitle", "getDescription", "getShortDescription", "getCategory", "getImage", "dynamicContentUrlProvider", "Lcom/amazon/rabbit/activityhub/network/DynamicContentUrlProvider;", "countryCode", "getToolBarTitle", "getCompletedText", "getMilestoneProgress", "Lcom/amazon/rabbit/activityhub/presentation/view/milestoneprogress/MilestonesProgressBarViewState;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BadgedObjective {

    /* JADX INFO: compiled from: BadgedObjective.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getDetailedTitle(BadgedObjective badgedObjective, StringService stringService, BadgeGateway badgeGateway) {
            Intrinsics.checkNotNullParameter(stringService, "stringService");
            Intrinsics.checkNotNullParameter(badgeGateway, "badgeGateway");
            return BadgedObjective.super.getDetailedTitle(stringService, badgeGateway);
        }

        @Deprecated
        public static MilestonesProgressBarViewState getMilestoneProgress(BadgedObjective badgedObjective) {
            return BadgedObjective.super.getMilestoneProgress();
        }
    }

    String getCategory(StringService stringService, BadgeGateway badgeGateway);

    String getCompletedText(StringService stringService);

    String getDescription(StringService stringService, BadgeGateway badgeGateway);

    default String getDetailedTitle(StringService stringService, BadgeGateway badgeGateway) {
        Intrinsics.checkNotNullParameter(stringService, "stringService");
        Intrinsics.checkNotNullParameter(badgeGateway, "badgeGateway");
        return getTitle(stringService, badgeGateway);
    }

    String getId();

    String getImage(DynamicContentUrlProvider dynamicContentUrlProvider, BadgeGateway badgeGateway, String countryCode);

    ZonedDateTime getLastUpdatedDateTime();

    default MilestonesProgressBarViewState getMilestoneProgress() {
        if (getStatus() != ObjectiveStatus.IN_PROGRESS || getProgress() == null) {
            return null;
        }
        ObjectiveProgress progress = getProgress();
        int progress2 = progress != null ? (int) progress.getProgress() : 0;
        ObjectiveProgress progress3 = getProgress();
        return new MilestonesProgressBarViewState(CollectionsKt__CollectionsJVMKt.listOf(new MilestonesProgressBarSegmentViewState(progress2, progress3 != null ? (int) progress3.getTarget() : 0, null, null, PromotionMilestoneStatus.ACTIVE_MILESTONE_IN_PROGRESS)), MilestonesProgressBarDisplayMode.PROGRESS_BAR_ONLY, DisplayOrientation.HORIZONTAL, R.dimen.yourDashboardAchievementsDetailsPageProgressBarThickness);
    }

    ObjectiveType getObjectiveType();

    ObjectiveProgress getProgress();

    ObjectiveProgressType getProgressType();

    String getShortDescription(StringService stringService, BadgeGateway badgeGateway);

    ObjectiveStatus getStatus();

    String getTitle(StringService stringService, BadgeGateway badgeGateway);

    String getToolBarTitle(StringService stringService);
}
