package com.amazon.rabbit.android.amxl.onroad.amazonbusinessservices.replenishments.selectFirstPendingSubstop;

import com.amazon.lastmile.itinerary.models.bundles.SubstopBundle;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectFirstPendingSubstopTaskContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\t\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004HÀ\u0003¢\u0006\u0002\b\nJ\u001b\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/selectFirstPendingSubstop/SelectFirstPendingSubstopTaskResult;", "", "firstPendingSubstop", "Lcom/amazon/lastmile/itinerary/models/bundles/SubstopBundle;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/SubstopBundle;", "<init>", "(Lcom/amazon/lastmile/itinerary/models/bundles/SubstopBundle;)V", "getFirstPendingSubstop$RabbitAMXLOnroad_Kotlin_release", "()Lcom/amazon/lastmile/itinerary/models/bundles/SubstopBundle;", "component1", "component1$RabbitAMXLOnroad_Kotlin_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectFirstPendingSubstopTaskResult {
    private final SubstopBundle firstPendingSubstop;

    public SelectFirstPendingSubstopTaskResult(SubstopBundle substopBundle) {
        this.firstPendingSubstop = substopBundle;
    }

    public static /* synthetic */ SelectFirstPendingSubstopTaskResult copy$default(SelectFirstPendingSubstopTaskResult selectFirstPendingSubstopTaskResult, SubstopBundle substopBundle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            substopBundle = selectFirstPendingSubstopTaskResult.firstPendingSubstop;
        }
        return selectFirstPendingSubstopTaskResult.copy(substopBundle);
    }

    /* JADX INFO: renamed from: component1$RabbitAMXLOnroad_Kotlin_release, reason: from getter */
    public final SubstopBundle getFirstPendingSubstop() {
        return this.firstPendingSubstop;
    }

    public final SelectFirstPendingSubstopTaskResult copy(SubstopBundle firstPendingSubstop) {
        return new SelectFirstPendingSubstopTaskResult(firstPendingSubstop);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SelectFirstPendingSubstopTaskResult) && Intrinsics.areEqual(this.firstPendingSubstop, ((SelectFirstPendingSubstopTaskResult) other).firstPendingSubstop);
    }

    public final SubstopBundle getFirstPendingSubstop$RabbitAMXLOnroad_Kotlin_release() {
        return this.firstPendingSubstop;
    }

    public int hashCode() {
        SubstopBundle substopBundle = this.firstPendingSubstop;
        if (substopBundle == null) {
            return 0;
        }
        return substopBundle.hashCode();
    }

    public String toString() {
        return "SelectFirstPendingSubstopTaskResult(firstPendingSubstop=" + this.firstPendingSubstop + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
