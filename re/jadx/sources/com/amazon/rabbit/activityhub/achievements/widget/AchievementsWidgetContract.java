package com.amazon.rabbit.activityhub.achievements.widget;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.achievements.model.DriverAchievementContent;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.TaskListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AchievementsWidgetContract.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/activityhub/achievements/widget/AchievementsWidgetContract;", "", "activityHubTaskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "driverAchievementContent", "Lcom/amazon/rabbit/activityhub/achievements/model/DriverAchievementContent;", "<init>", "(Lcom/amazon/rabbit/platform/tasks/TaskListener;Lcom/amazon/rabbit/activityhub/achievements/model/DriverAchievementContent;)V", "getActivityHubTaskListener", "()Lcom/amazon/rabbit/platform/tasks/TaskListener;", "getDriverAchievementContent", "()Lcom/amazon/rabbit/activityhub/achievements/model/DriverAchievementContent;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AchievementsWidgetContract {
    public static final int $stable = 8;
    private final TaskListener activityHubTaskListener;
    private final DriverAchievementContent driverAchievementContent;

    public AchievementsWidgetContract(TaskListener activityHubTaskListener, DriverAchievementContent driverAchievementContent) {
        Intrinsics.checkNotNullParameter(activityHubTaskListener, "activityHubTaskListener");
        this.activityHubTaskListener = activityHubTaskListener;
        this.driverAchievementContent = driverAchievementContent;
    }

    public static /* synthetic */ AchievementsWidgetContract copy$default(AchievementsWidgetContract achievementsWidgetContract, TaskListener taskListener, DriverAchievementContent driverAchievementContent, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            taskListener = achievementsWidgetContract.activityHubTaskListener;
        }
        if ((i2 & 2) != 0) {
            driverAchievementContent = achievementsWidgetContract.driverAchievementContent;
        }
        return achievementsWidgetContract.copy(taskListener, driverAchievementContent);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TaskListener getActivityHubTaskListener() {
        return this.activityHubTaskListener;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DriverAchievementContent getDriverAchievementContent() {
        return this.driverAchievementContent;
    }

    public final AchievementsWidgetContract copy(TaskListener activityHubTaskListener, DriverAchievementContent driverAchievementContent) {
        Intrinsics.checkNotNullParameter(activityHubTaskListener, "activityHubTaskListener");
        return new AchievementsWidgetContract(activityHubTaskListener, driverAchievementContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AchievementsWidgetContract)) {
            return false;
        }
        AchievementsWidgetContract achievementsWidgetContract = (AchievementsWidgetContract) other;
        return Intrinsics.areEqual(this.activityHubTaskListener, achievementsWidgetContract.activityHubTaskListener) && Intrinsics.areEqual(this.driverAchievementContent, achievementsWidgetContract.driverAchievementContent);
    }

    public final TaskListener getActivityHubTaskListener() {
        return this.activityHubTaskListener;
    }

    public final DriverAchievementContent getDriverAchievementContent() {
        return this.driverAchievementContent;
    }

    public int hashCode() {
        int iHashCode = this.activityHubTaskListener.hashCode() * 31;
        DriverAchievementContent driverAchievementContent = this.driverAchievementContent;
        return iHashCode + (driverAchievementContent == null ? 0 : driverAchievementContent.hashCode());
    }

    public String toString() {
        return "AchievementsWidgetContract(activityHubTaskListener=" + this.activityHubTaskListener + ", driverAchievementContent=" + this.driverAchievementContent + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
