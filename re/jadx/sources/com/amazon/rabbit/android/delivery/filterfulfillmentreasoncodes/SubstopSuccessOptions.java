package com.amazon.rabbit.android.delivery.filterfulfillmentreasoncodes;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.models.FulfillmentReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FilterFulfillmentReasonCodesTask.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u00060\u0006j\u0002`\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\f\u0012\b\u0012\u00060\u0006j\u0002`\u00070\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\b\u0012\u00060\u0006j\u0002`\u00070\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0004\u001a\f\u0012\b\u0012\u00060\u0006j\u0002`\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/delivery/filterfulfillmentreasoncodes/SubstopSuccessOptions;", "", "substopId", "", "options", "", "Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentReason;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getSubstopId", "()Ljava/lang/String;", "getOptions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubstopSuccessOptions {
    private final List<FulfillmentReason> options;
    private final String substopId;

    /* JADX WARN: Multi-variable type inference failed */
    public SubstopSuccessOptions(String substopId, List<? extends FulfillmentReason> options) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(options, "options");
        this.substopId = substopId;
        this.options = options;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubstopSuccessOptions copy$default(SubstopSuccessOptions substopSuccessOptions, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = substopSuccessOptions.substopId;
        }
        if ((i2 & 2) != 0) {
            list = substopSuccessOptions.options;
        }
        return substopSuccessOptions.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubstopId() {
        return this.substopId;
    }

    public final List<FulfillmentReason> component2() {
        return this.options;
    }

    public final SubstopSuccessOptions copy(String substopId, List<? extends FulfillmentReason> options) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(options, "options");
        return new SubstopSuccessOptions(substopId, options);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubstopSuccessOptions)) {
            return false;
        }
        SubstopSuccessOptions substopSuccessOptions = (SubstopSuccessOptions) other;
        return Intrinsics.areEqual(this.substopId, substopSuccessOptions.substopId) && Intrinsics.areEqual(this.options, substopSuccessOptions.options);
    }

    public final List<FulfillmentReason> getOptions() {
        return this.options;
    }

    public final String getSubstopId() {
        return this.substopId;
    }

    public int hashCode() {
        return this.options.hashCode() + (this.substopId.hashCode() * 31);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("SubstopSuccessOptions(substopId=", this.substopId, ", options=", CrashDetailKeys.CLOSED_PARENTHESIS, this.options);
    }
}
