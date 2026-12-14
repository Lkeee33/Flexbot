package com.amazon.rabbit.activityhub.objectives;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: ObjectiveProgress.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/activityhub/objectives/ObjectiveProgress;", "", "progress", "", TypedValues.AttributesType.S_TARGET, "<init>", "(JJ)V", "getProgress", "()J", "getTarget", "totalProgress", "", "getTotalProgress", "()D", "isComplete", "", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ObjectiveProgress {
    public static final int $stable = 0;
    private final long progress;
    private final long target;

    public ObjectiveProgress(long j2, long j3) {
        this.progress = j2;
        this.target = j3;
    }

    public static /* synthetic */ ObjectiveProgress copy$default(ObjectiveProgress objectiveProgress, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = objectiveProgress.progress;
        }
        if ((i2 & 2) != 0) {
            j3 = objectiveProgress.target;
        }
        return objectiveProgress.copy(j2, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTarget() {
        return this.target;
    }

    public final ObjectiveProgress copy(long progress, long target) {
        return new ObjectiveProgress(progress, target);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ObjectiveProgress)) {
            return false;
        }
        ObjectiveProgress objectiveProgress = (ObjectiveProgress) other;
        return this.progress == objectiveProgress.progress && this.target == objectiveProgress.target;
    }

    public final long getProgress() {
        return this.progress;
    }

    public final long getTarget() {
        return this.target;
    }

    public final double getTotalProgress() {
        long j2 = this.target;
        if (((int) j2) == 0) {
            return 0.0d;
        }
        return this.progress / j2;
    }

    public int hashCode() {
        return Long.hashCode(this.target) + (Long.hashCode(this.progress) * 31);
    }

    public final boolean isComplete() {
        return getTotalProgress() >= 1.0d;
    }

    public String toString() {
        return PendingValue$$ExternalSyntheticOutline0.m(this.target, CrashDetailKeys.CLOSED_PARENTHESIS, CCMParameters$$ExternalSyntheticOutline0.m(this.progress, "ObjectiveProgress(progress=", ", target="));
    }
}
