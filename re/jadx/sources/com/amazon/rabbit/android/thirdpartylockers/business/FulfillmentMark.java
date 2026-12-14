package com.amazon.rabbit.android.thirdpartylockers.business;

import com.amazon.lastmile.itinerary.models.FulfillmentCompletionStatus;
import com.amazon.lastmile.itinerary.models.FulfillmentReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopBundleExtensions.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\r\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/business/FulfillmentMark;", "", "completionStatus", "Lcom/amazon/lastmile/itinerary/models/FulfillmentCompletionStatus;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentCompletionStatus;", "reason", "Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "<init>", "(Lcom/amazon/lastmile/itinerary/models/FulfillmentCompletionStatus;Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;)V", "getCompletionStatus", "()Lcom/amazon/lastmile/itinerary/models/FulfillmentCompletionStatus;", "getReason", "()Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FulfillmentMark {
    private final FulfillmentCompletionStatus completionStatus;
    private final FulfillmentReason reason;

    public FulfillmentMark(FulfillmentCompletionStatus completionStatus, FulfillmentReason reason) {
        Intrinsics.checkNotNullParameter(completionStatus, "completionStatus");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.completionStatus = completionStatus;
        this.reason = reason;
    }

    public static /* synthetic */ FulfillmentMark copy$default(FulfillmentMark fulfillmentMark, FulfillmentCompletionStatus fulfillmentCompletionStatus, FulfillmentReason fulfillmentReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            fulfillmentCompletionStatus = fulfillmentMark.completionStatus;
        }
        if ((i2 & 2) != 0) {
            fulfillmentReason = fulfillmentMark.reason;
        }
        return fulfillmentMark.copy(fulfillmentCompletionStatus, fulfillmentReason);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FulfillmentCompletionStatus getCompletionStatus() {
        return this.completionStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FulfillmentReason getReason() {
        return this.reason;
    }

    public final FulfillmentMark copy(FulfillmentCompletionStatus completionStatus, FulfillmentReason reason) {
        Intrinsics.checkNotNullParameter(completionStatus, "completionStatus");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new FulfillmentMark(completionStatus, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FulfillmentMark)) {
            return false;
        }
        FulfillmentMark fulfillmentMark = (FulfillmentMark) other;
        return this.completionStatus == fulfillmentMark.completionStatus && this.reason == fulfillmentMark.reason;
    }

    public final FulfillmentCompletionStatus getCompletionStatus() {
        return this.completionStatus;
    }

    public final FulfillmentReason getReason() {
        return this.reason;
    }

    public int hashCode() {
        return this.reason.hashCode() + (this.completionStatus.hashCode() * 31);
    }

    public String toString() {
        return "FulfillmentMark(completionStatus=" + this.completionStatus + ", reason=" + this.reason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
