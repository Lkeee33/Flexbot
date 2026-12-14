package com.amazon.rabbit.activityhub.standingsV3.performanceInsight.modals;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.standingsV3.model.PerformanceInsight;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformanceInsightModalsContract.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/performanceInsight/modals/PerformanceInsightModalsContract;", "", "performanceInsight", "Lcom/amazon/rabbit/activityhub/standingsV3/model/PerformanceInsight;", "<init>", "(Lcom/amazon/rabbit/activityhub/standingsV3/model/PerformanceInsight;)V", "getPerformanceInsight", "()Lcom/amazon/rabbit/activityhub/standingsV3/model/PerformanceInsight;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PerformanceInsightModalsContract {
    public static final int $stable = 8;
    private final PerformanceInsight performanceInsight;

    public PerformanceInsightModalsContract(PerformanceInsight performanceInsight) {
        Intrinsics.checkNotNullParameter(performanceInsight, "performanceInsight");
        this.performanceInsight = performanceInsight;
    }

    public static /* synthetic */ PerformanceInsightModalsContract copy$default(PerformanceInsightModalsContract performanceInsightModalsContract, PerformanceInsight performanceInsight, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            performanceInsight = performanceInsightModalsContract.performanceInsight;
        }
        return performanceInsightModalsContract.copy(performanceInsight);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PerformanceInsight getPerformanceInsight() {
        return this.performanceInsight;
    }

    public final PerformanceInsightModalsContract copy(PerformanceInsight performanceInsight) {
        Intrinsics.checkNotNullParameter(performanceInsight, "performanceInsight");
        return new PerformanceInsightModalsContract(performanceInsight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PerformanceInsightModalsContract) && Intrinsics.areEqual(this.performanceInsight, ((PerformanceInsightModalsContract) other).performanceInsight);
    }

    public final PerformanceInsight getPerformanceInsight() {
        return this.performanceInsight;
    }

    public int hashCode() {
        return this.performanceInsight.hashCode();
    }

    public String toString() {
        return "PerformanceInsightModalsContract(performanceInsight=" + this.performanceInsight + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
