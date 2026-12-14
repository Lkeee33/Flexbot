package com.amazon.rabbit.activityhub.rewards.widget.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.rewards.model.DriverRewardsContent;
import com.amazon.rabbit.activityhub.standings.model.DriverStandingContent;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.TaskListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsWidgetContract.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/widget/bric/RewardsWidgetContract;", "", "activityHubTaskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "driverRewardsContent", "Lcom/amazon/rabbit/activityhub/rewards/model/DriverRewardsContent;", "driverStandingContent", "Lcom/amazon/rabbit/activityhub/standings/model/DriverStandingContent;", "<init>", "(Lcom/amazon/rabbit/platform/tasks/TaskListener;Lcom/amazon/rabbit/activityhub/rewards/model/DriverRewardsContent;Lcom/amazon/rabbit/activityhub/standings/model/DriverStandingContent;)V", "getActivityHubTaskListener", "()Lcom/amazon/rabbit/platform/tasks/TaskListener;", "getDriverRewardsContent", "()Lcom/amazon/rabbit/activityhub/rewards/model/DriverRewardsContent;", "getDriverStandingContent", "()Lcom/amazon/rabbit/activityhub/standings/model/DriverStandingContent;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsWidgetContract {
    public static final int $stable = 8;
    private final TaskListener activityHubTaskListener;
    private final DriverRewardsContent driverRewardsContent;
    private final DriverStandingContent driverStandingContent;

    public RewardsWidgetContract(TaskListener activityHubTaskListener, DriverRewardsContent driverRewardsContent, DriverStandingContent driverStandingContent) {
        Intrinsics.checkNotNullParameter(activityHubTaskListener, "activityHubTaskListener");
        this.activityHubTaskListener = activityHubTaskListener;
        this.driverRewardsContent = driverRewardsContent;
        this.driverStandingContent = driverStandingContent;
    }

    public static /* synthetic */ RewardsWidgetContract copy$default(RewardsWidgetContract rewardsWidgetContract, TaskListener taskListener, DriverRewardsContent driverRewardsContent, DriverStandingContent driverStandingContent, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            taskListener = rewardsWidgetContract.activityHubTaskListener;
        }
        if ((i2 & 2) != 0) {
            driverRewardsContent = rewardsWidgetContract.driverRewardsContent;
        }
        if ((i2 & 4) != 0) {
            driverStandingContent = rewardsWidgetContract.driverStandingContent;
        }
        return rewardsWidgetContract.copy(taskListener, driverRewardsContent, driverStandingContent);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TaskListener getActivityHubTaskListener() {
        return this.activityHubTaskListener;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DriverRewardsContent getDriverRewardsContent() {
        return this.driverRewardsContent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DriverStandingContent getDriverStandingContent() {
        return this.driverStandingContent;
    }

    public final RewardsWidgetContract copy(TaskListener activityHubTaskListener, DriverRewardsContent driverRewardsContent, DriverStandingContent driverStandingContent) {
        Intrinsics.checkNotNullParameter(activityHubTaskListener, "activityHubTaskListener");
        return new RewardsWidgetContract(activityHubTaskListener, driverRewardsContent, driverStandingContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsWidgetContract)) {
            return false;
        }
        RewardsWidgetContract rewardsWidgetContract = (RewardsWidgetContract) other;
        return Intrinsics.areEqual(this.activityHubTaskListener, rewardsWidgetContract.activityHubTaskListener) && Intrinsics.areEqual(this.driverRewardsContent, rewardsWidgetContract.driverRewardsContent) && Intrinsics.areEqual(this.driverStandingContent, rewardsWidgetContract.driverStandingContent);
    }

    public final TaskListener getActivityHubTaskListener() {
        return this.activityHubTaskListener;
    }

    public final DriverRewardsContent getDriverRewardsContent() {
        return this.driverRewardsContent;
    }

    public final DriverStandingContent getDriverStandingContent() {
        return this.driverStandingContent;
    }

    public int hashCode() {
        int iHashCode = this.activityHubTaskListener.hashCode() * 31;
        DriverRewardsContent driverRewardsContent = this.driverRewardsContent;
        int iHashCode2 = (iHashCode + (driverRewardsContent == null ? 0 : driverRewardsContent.hashCode())) * 31;
        DriverStandingContent driverStandingContent = this.driverStandingContent;
        return iHashCode2 + (driverStandingContent != null ? driverStandingContent.hashCode() : 0);
    }

    public String toString() {
        return "RewardsWidgetContract(activityHubTaskListener=" + this.activityHubTaskListener + ", driverRewardsContent=" + this.driverRewardsContent + ", driverStandingContent=" + this.driverStandingContent + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
