package com.amazon.flex.scheduling.offers.common.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferFilterModel.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003HÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004HÆ\u0003J=\u0010\u0010\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R#\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/model/DeliveryRequestFilter;", "Lcom/amazon/flex/scheduling/offers/common/model/OfferFilter;", "deliveryRequestOptions", "", "Lkotlin/Pair;", "", "", "deliveryRequest", "<init>", "(Ljava/util/List;Lkotlin/Pair;)V", "getDeliveryRequestOptions", "()Ljava/util/List;", "getDeliveryRequest", "()Lkotlin/Pair;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeliveryRequestFilter extends OfferFilter {
    public static final int $stable = 8;
    private final Pair<Double, Integer> deliveryRequest;
    private final List<Pair<Double, Integer>> deliveryRequestOptions;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeliveryRequestFilter(List<Pair<Double, Integer>> deliveryRequestOptions, Pair<Double, Integer> pair) {
        super(null);
        Intrinsics.checkNotNullParameter(deliveryRequestOptions, "deliveryRequestOptions");
        this.deliveryRequestOptions = deliveryRequestOptions;
        this.deliveryRequest = pair;
    }

    public /* synthetic */ DeliveryRequestFilter(List list, Pair pair, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? null : pair);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeliveryRequestFilter copy$default(DeliveryRequestFilter deliveryRequestFilter, List list, Pair pair, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = deliveryRequestFilter.deliveryRequestOptions;
        }
        if ((i2 & 2) != 0) {
            pair = deliveryRequestFilter.deliveryRequest;
        }
        return deliveryRequestFilter.copy(list, pair);
    }

    public final List<Pair<Double, Integer>> component1() {
        return this.deliveryRequestOptions;
    }

    public final Pair<Double, Integer> component2() {
        return this.deliveryRequest;
    }

    public final DeliveryRequestFilter copy(List<Pair<Double, Integer>> deliveryRequestOptions, Pair<Double, Integer> deliveryRequest) {
        Intrinsics.checkNotNullParameter(deliveryRequestOptions, "deliveryRequestOptions");
        return new DeliveryRequestFilter(deliveryRequestOptions, deliveryRequest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryRequestFilter)) {
            return false;
        }
        DeliveryRequestFilter deliveryRequestFilter = (DeliveryRequestFilter) other;
        return Intrinsics.areEqual(this.deliveryRequestOptions, deliveryRequestFilter.deliveryRequestOptions) && Intrinsics.areEqual(this.deliveryRequest, deliveryRequestFilter.deliveryRequest);
    }

    public final Pair<Double, Integer> getDeliveryRequest() {
        return this.deliveryRequest;
    }

    public final List<Pair<Double, Integer>> getDeliveryRequestOptions() {
        return this.deliveryRequestOptions;
    }

    public int hashCode() {
        int iHashCode = this.deliveryRequestOptions.hashCode() * 31;
        Pair<Double, Integer> pair = this.deliveryRequest;
        return iHashCode + (pair == null ? 0 : pair.hashCode());
    }

    public String toString() {
        return "DeliveryRequestFilter(deliveryRequestOptions=" + this.deliveryRequestOptions + ", deliveryRequest=" + this.deliveryRequest + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
