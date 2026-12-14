package com.amazon.rabbit.activityhub.rewards.webview.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.TaskListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebDisplayViewContract.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/webview/bric/WebDisplayViewContract;", "", "activityHubTaskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "<init>", "(Lcom/amazon/rabbit/platform/tasks/TaskListener;)V", "getActivityHubTaskListener", "()Lcom/amazon/rabbit/platform/tasks/TaskListener;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WebDisplayViewContract {
    public static final int $stable = 8;
    private final TaskListener activityHubTaskListener;

    public WebDisplayViewContract(TaskListener activityHubTaskListener) {
        Intrinsics.checkNotNullParameter(activityHubTaskListener, "activityHubTaskListener");
        this.activityHubTaskListener = activityHubTaskListener;
    }

    public static /* synthetic */ WebDisplayViewContract copy$default(WebDisplayViewContract webDisplayViewContract, TaskListener taskListener, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            taskListener = webDisplayViewContract.activityHubTaskListener;
        }
        return webDisplayViewContract.copy(taskListener);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TaskListener getActivityHubTaskListener() {
        return this.activityHubTaskListener;
    }

    public final WebDisplayViewContract copy(TaskListener activityHubTaskListener) {
        Intrinsics.checkNotNullParameter(activityHubTaskListener, "activityHubTaskListener");
        return new WebDisplayViewContract(activityHubTaskListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof WebDisplayViewContract) && Intrinsics.areEqual(this.activityHubTaskListener, ((WebDisplayViewContract) other).activityHubTaskListener);
    }

    public final TaskListener getActivityHubTaskListener() {
        return this.activityHubTaskListener;
    }

    public int hashCode() {
        return this.activityHubTaskListener.hashCode();
    }

    public String toString() {
        return "WebDisplayViewContract(activityHubTaskListener=" + this.activityHubTaskListener + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
