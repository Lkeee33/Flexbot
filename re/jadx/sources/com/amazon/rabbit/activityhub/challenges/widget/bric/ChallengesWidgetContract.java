package com.amazon.rabbit.activityhub.challenges.widget.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.achievements.model.DriverAchievementContent;
import com.amazon.rabbit.activityhub.promotions.model.DriverPromotionsContent;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.TaskListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChallengesWidgetContract.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/activityhub/challenges/widget/bric/ChallengesWidgetContract;", "", "isPromotionsEnabled", "", "achievementsDocument", "Lcom/amazon/rabbit/activityhub/achievements/model/DriverAchievementContent;", "promotionsDocument", "Lcom/amazon/rabbit/activityhub/promotions/model/DriverPromotionsContent;", "activityHubTaskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "<init>", "(ZLcom/amazon/rabbit/activityhub/achievements/model/DriverAchievementContent;Lcom/amazon/rabbit/activityhub/promotions/model/DriverPromotionsContent;Lcom/amazon/rabbit/platform/tasks/TaskListener;)V", "()Z", "getAchievementsDocument", "()Lcom/amazon/rabbit/activityhub/achievements/model/DriverAchievementContent;", "getPromotionsDocument", "()Lcom/amazon/rabbit/activityhub/promotions/model/DriverPromotionsContent;", "getActivityHubTaskListener", "()Lcom/amazon/rabbit/platform/tasks/TaskListener;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChallengesWidgetContract {
    public static final int $stable = 8;
    private final DriverAchievementContent achievementsDocument;
    private final TaskListener activityHubTaskListener;
    private final boolean isPromotionsEnabled;
    private final DriverPromotionsContent promotionsDocument;

    public ChallengesWidgetContract(boolean z2, DriverAchievementContent driverAchievementContent, DriverPromotionsContent driverPromotionsContent, TaskListener activityHubTaskListener) {
        Intrinsics.checkNotNullParameter(activityHubTaskListener, "activityHubTaskListener");
        this.isPromotionsEnabled = z2;
        this.achievementsDocument = driverAchievementContent;
        this.promotionsDocument = driverPromotionsContent;
        this.activityHubTaskListener = activityHubTaskListener;
    }

    public static /* synthetic */ ChallengesWidgetContract copy$default(ChallengesWidgetContract challengesWidgetContract, boolean z2, DriverAchievementContent driverAchievementContent, DriverPromotionsContent driverPromotionsContent, TaskListener taskListener, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = challengesWidgetContract.isPromotionsEnabled;
        }
        if ((i2 & 2) != 0) {
            driverAchievementContent = challengesWidgetContract.achievementsDocument;
        }
        if ((i2 & 4) != 0) {
            driverPromotionsContent = challengesWidgetContract.promotionsDocument;
        }
        if ((i2 & 8) != 0) {
            taskListener = challengesWidgetContract.activityHubTaskListener;
        }
        return challengesWidgetContract.copy(z2, driverAchievementContent, driverPromotionsContent, taskListener);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsPromotionsEnabled() {
        return this.isPromotionsEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DriverAchievementContent getAchievementsDocument() {
        return this.achievementsDocument;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DriverPromotionsContent getPromotionsDocument() {
        return this.promotionsDocument;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TaskListener getActivityHubTaskListener() {
        return this.activityHubTaskListener;
    }

    public final ChallengesWidgetContract copy(boolean isPromotionsEnabled, DriverAchievementContent achievementsDocument, DriverPromotionsContent promotionsDocument, TaskListener activityHubTaskListener) {
        Intrinsics.checkNotNullParameter(activityHubTaskListener, "activityHubTaskListener");
        return new ChallengesWidgetContract(isPromotionsEnabled, achievementsDocument, promotionsDocument, activityHubTaskListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChallengesWidgetContract)) {
            return false;
        }
        ChallengesWidgetContract challengesWidgetContract = (ChallengesWidgetContract) other;
        return this.isPromotionsEnabled == challengesWidgetContract.isPromotionsEnabled && Intrinsics.areEqual(this.achievementsDocument, challengesWidgetContract.achievementsDocument) && Intrinsics.areEqual(this.promotionsDocument, challengesWidgetContract.promotionsDocument) && Intrinsics.areEqual(this.activityHubTaskListener, challengesWidgetContract.activityHubTaskListener);
    }

    public final DriverAchievementContent getAchievementsDocument() {
        return this.achievementsDocument;
    }

    public final TaskListener getActivityHubTaskListener() {
        return this.activityHubTaskListener;
    }

    public final DriverPromotionsContent getPromotionsDocument() {
        return this.promotionsDocument;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isPromotionsEnabled) * 31;
        DriverAchievementContent driverAchievementContent = this.achievementsDocument;
        int iHashCode2 = (iHashCode + (driverAchievementContent == null ? 0 : driverAchievementContent.hashCode())) * 31;
        DriverPromotionsContent driverPromotionsContent = this.promotionsDocument;
        return this.activityHubTaskListener.hashCode() + ((iHashCode2 + (driverPromotionsContent != null ? driverPromotionsContent.hashCode() : 0)) * 31);
    }

    public final boolean isPromotionsEnabled() {
        return this.isPromotionsEnabled;
    }

    public String toString() {
        return "ChallengesWidgetContract(isPromotionsEnabled=" + this.isPromotionsEnabled + ", achievementsDocument=" + this.achievementsDocument + ", promotionsDocument=" + this.promotionsDocument + ", activityHubTaskListener=" + this.activityHubTaskListener + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
