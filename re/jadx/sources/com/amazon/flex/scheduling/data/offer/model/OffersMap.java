package com.amazon.flex.scheduling.data.offer.model;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OffersMap.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0003J%\u0010\f\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/OffersMap;", "", "offers", "", "Lcom/amazon/flex/scheduling/data/offer/model/GroupedBy;", "", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "<init>", "(Ljava/util/Map;)V", "getOffers", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OffersMap {
    public static final int $stable = 8;
    private final Map<GroupedBy, List<Offer>> offers;

    /* JADX WARN: Multi-variable type inference failed */
    public OffersMap(Map<GroupedBy, ? extends List<Offer>> offers) {
        Intrinsics.checkNotNullParameter(offers, "offers");
        this.offers = offers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OffersMap copy$default(OffersMap offersMap, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = offersMap.offers;
        }
        return offersMap.copy(map);
    }

    public final Map<GroupedBy, List<Offer>> component1() {
        return this.offers;
    }

    public final OffersMap copy(Map<GroupedBy, ? extends List<Offer>> offers) {
        Intrinsics.checkNotNullParameter(offers, "offers");
        return new OffersMap(offers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OffersMap) && Intrinsics.areEqual(this.offers, ((OffersMap) other).offers);
    }

    public final Map<GroupedBy, List<Offer>> getOffers() {
        return this.offers;
    }

    public int hashCode() {
        return this.offers.hashCode();
    }

    public String toString() {
        return DoubleList$$ExternalSyntheticOutline1.m("OffersMap(offers=", CrashDetailKeys.CLOSED_PARENTHESIS, this.offers);
    }
}
