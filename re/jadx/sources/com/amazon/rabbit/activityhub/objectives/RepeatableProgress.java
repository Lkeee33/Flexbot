package com.amazon.rabbit.activityhub.objectives;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RepeatableProgress.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/activityhub/objectives/RepeatableProgress;", "Lcom/amazon/rabbit/activityhub/objectives/Repeatable;", "earnedCount", "", "progress", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveProgress;", "status", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveStatus;", "<init>", "(ILcom/amazon/rabbit/activityhub/objectives/ObjectiveProgress;Lcom/amazon/rabbit/activityhub/objectives/ObjectiveStatus;)V", "getEarnedCount", "()I", "getProgress", "()Lcom/amazon/rabbit/activityhub/objectives/ObjectiveProgress;", "getStatus", "()Lcom/amazon/rabbit/activityhub/objectives/ObjectiveStatus;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class RepeatableProgress implements Repeatable {
    public static final int $stable = 0;
    private final int earnedCount;
    private final ObjectiveProgress progress;
    private final ObjectiveStatus status;

    public RepeatableProgress(int i2, ObjectiveProgress progress, ObjectiveStatus status) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(status, "status");
        this.earnedCount = i2;
        this.progress = progress;
        this.status = status;
    }

    @Override // com.amazon.rabbit.activityhub.objectives.Repeatable
    public int getEarnedCount() {
        return this.earnedCount;
    }

    @Override // com.amazon.rabbit.activityhub.objectives.Progressable
    public ObjectiveProgress getProgress() {
        return this.progress;
    }

    @Override // com.amazon.rabbit.activityhub.objectives.Completable
    public ObjectiveStatus getStatus() {
        return this.status;
    }
}
