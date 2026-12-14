package com.amazon.rabbit.activityhub.challengesV2.widget;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: ChallengesV2WidgetViewState.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2Progress;", "", "progress", "", TypedValues.AttributesType.S_TARGET, "<init>", "(JJ)V", "getProgress", "()J", "getTarget", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChallengesV2Progress {
    public static final int $stable = 0;
    private final long progress;
    private final long target;

    public ChallengesV2Progress(long j2, long j3) {
        this.progress = j2;
        this.target = j3;
    }

    public static /* synthetic */ ChallengesV2Progress copy$default(ChallengesV2Progress challengesV2Progress, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = challengesV2Progress.progress;
        }
        if ((i2 & 2) != 0) {
            j3 = challengesV2Progress.target;
        }
        return challengesV2Progress.copy(j2, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTarget() {
        return this.target;
    }

    public final ChallengesV2Progress copy(long progress, long target) {
        return new ChallengesV2Progress(progress, target);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChallengesV2Progress)) {
            return false;
        }
        ChallengesV2Progress challengesV2Progress = (ChallengesV2Progress) other;
        return this.progress == challengesV2Progress.progress && this.target == challengesV2Progress.target;
    }

    public final long getProgress() {
        return this.progress;
    }

    public final long getTarget() {
        return this.target;
    }

    public int hashCode() {
        return Long.hashCode(this.target) + (Long.hashCode(this.progress) * 31);
    }

    public String toString() {
        return PendingValue$$ExternalSyntheticOutline0.m(this.target, CrashDetailKeys.CLOSED_PARENTHESIS, CCMParameters$$ExternalSyntheticOutline0.m(this.progress, "ChallengesV2Progress(progress=", ", target="));
    }
}
