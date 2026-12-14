package com.amazon.rabbit.activityhub.standingsV3.widget;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.standings.model.DriverStandingContent;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.TaskListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandingWidgetContractV3.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/widget/StandingWidgetContractV3;", "", "activityHubTaskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "standingsDocument", "Lcom/amazon/rabbit/activityhub/standings/model/DriverStandingContent;", "<init>", "(Lcom/amazon/rabbit/platform/tasks/TaskListener;Lcom/amazon/rabbit/activityhub/standings/model/DriverStandingContent;)V", "getActivityHubTaskListener", "()Lcom/amazon/rabbit/platform/tasks/TaskListener;", "getStandingsDocument", "()Lcom/amazon/rabbit/activityhub/standings/model/DriverStandingContent;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StandingWidgetContractV3 {
    public static final int $stable = 8;
    private final TaskListener activityHubTaskListener;
    private final DriverStandingContent standingsDocument;

    public StandingWidgetContractV3(TaskListener activityHubTaskListener, DriverStandingContent driverStandingContent) {
        Intrinsics.checkNotNullParameter(activityHubTaskListener, "activityHubTaskListener");
        this.activityHubTaskListener = activityHubTaskListener;
        this.standingsDocument = driverStandingContent;
    }

    public static /* synthetic */ StandingWidgetContractV3 copy$default(StandingWidgetContractV3 standingWidgetContractV3, TaskListener taskListener, DriverStandingContent driverStandingContent, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            taskListener = standingWidgetContractV3.activityHubTaskListener;
        }
        if ((i2 & 2) != 0) {
            driverStandingContent = standingWidgetContractV3.standingsDocument;
        }
        return standingWidgetContractV3.copy(taskListener, driverStandingContent);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TaskListener getActivityHubTaskListener() {
        return this.activityHubTaskListener;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DriverStandingContent getStandingsDocument() {
        return this.standingsDocument;
    }

    public final StandingWidgetContractV3 copy(TaskListener activityHubTaskListener, DriverStandingContent standingsDocument) {
        Intrinsics.checkNotNullParameter(activityHubTaskListener, "activityHubTaskListener");
        return new StandingWidgetContractV3(activityHubTaskListener, standingsDocument);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandingWidgetContractV3)) {
            return false;
        }
        StandingWidgetContractV3 standingWidgetContractV3 = (StandingWidgetContractV3) other;
        return Intrinsics.areEqual(this.activityHubTaskListener, standingWidgetContractV3.activityHubTaskListener) && Intrinsics.areEqual(this.standingsDocument, standingWidgetContractV3.standingsDocument);
    }

    public final TaskListener getActivityHubTaskListener() {
        return this.activityHubTaskListener;
    }

    public final DriverStandingContent getStandingsDocument() {
        return this.standingsDocument;
    }

    public int hashCode() {
        int iHashCode = this.activityHubTaskListener.hashCode() * 31;
        DriverStandingContent driverStandingContent = this.standingsDocument;
        return iHashCode + (driverStandingContent == null ? 0 : driverStandingContent.hashCode());
    }

    public String toString() {
        return "StandingWidgetContractV3(activityHubTaskListener=" + this.activityHubTaskListener + ", standingsDocument=" + this.standingsDocument + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
