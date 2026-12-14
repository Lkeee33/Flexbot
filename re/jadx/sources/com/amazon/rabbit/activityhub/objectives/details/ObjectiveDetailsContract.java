package com.amazon.rabbit.activityhub.objectives.details;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.objectives.BadgedObjective;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.TaskListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ObjectiveDetailsContract.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/activityhub/objectives/details/ObjectiveDetailsContract;", "", "objective", "Lcom/amazon/rabbit/activityhub/objectives/BadgedObjective;", "countryCode", "", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "<init>", "(Lcom/amazon/rabbit/activityhub/objectives/BadgedObjective;Ljava/lang/String;Lcom/amazon/rabbit/platform/tasks/TaskListener;)V", "getObjective", "()Lcom/amazon/rabbit/activityhub/objectives/BadgedObjective;", "getCountryCode", "()Ljava/lang/String;", "getTaskListener", "()Lcom/amazon/rabbit/platform/tasks/TaskListener;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ObjectiveDetailsContract {
    public static final int $stable = 8;
    private final String countryCode;
    private final BadgedObjective objective;
    private final TaskListener taskListener;

    public ObjectiveDetailsContract(BadgedObjective objective, String countryCode, TaskListener taskListener) {
        Intrinsics.checkNotNullParameter(objective, "objective");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        this.objective = objective;
        this.countryCode = countryCode;
        this.taskListener = taskListener;
    }

    public static /* synthetic */ ObjectiveDetailsContract copy$default(ObjectiveDetailsContract objectiveDetailsContract, BadgedObjective badgedObjective, String str, TaskListener taskListener, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            badgedObjective = objectiveDetailsContract.objective;
        }
        if ((i2 & 2) != 0) {
            str = objectiveDetailsContract.countryCode;
        }
        if ((i2 & 4) != 0) {
            taskListener = objectiveDetailsContract.taskListener;
        }
        return objectiveDetailsContract.copy(badgedObjective, str, taskListener);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BadgedObjective getObjective() {
        return this.objective;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TaskListener getTaskListener() {
        return this.taskListener;
    }

    public final ObjectiveDetailsContract copy(BadgedObjective objective, String countryCode, TaskListener taskListener) {
        Intrinsics.checkNotNullParameter(objective, "objective");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        return new ObjectiveDetailsContract(objective, countryCode, taskListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ObjectiveDetailsContract)) {
            return false;
        }
        ObjectiveDetailsContract objectiveDetailsContract = (ObjectiveDetailsContract) other;
        return Intrinsics.areEqual(this.objective, objectiveDetailsContract.objective) && Intrinsics.areEqual(this.countryCode, objectiveDetailsContract.countryCode) && Intrinsics.areEqual(this.taskListener, objectiveDetailsContract.taskListener);
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final BadgedObjective getObjective() {
        return this.objective;
    }

    public final TaskListener getTaskListener() {
        return this.taskListener;
    }

    public int hashCode() {
        return this.taskListener.hashCode() + c$$ExternalSyntheticOutline0.m(this.objective.hashCode() * 31, 31, this.countryCode);
    }

    public String toString() {
        return "ObjectiveDetailsContract(objective=" + this.objective + ", countryCode=" + this.countryCode + ", taskListener=" + this.taskListener + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
