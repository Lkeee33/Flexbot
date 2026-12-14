package com.amazon.flex.scheduling.offers.calendar.exclusive;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.data.offer.model.Offer;
import com.amazon.flex.scheduling.vegas.VegasViewState;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExclusiveOffersViewModel.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/offers/calendar/exclusive/StartOfferDetails;", "Lcom/amazon/flex/scheduling/vegas/VegasViewState;", "offer", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/Offer;)V", "getOffer", "()Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StartOfferDetails implements VegasViewState {
    public static final int $stable = 8;
    private final Offer offer;

    public StartOfferDetails(Offer offer) {
        Intrinsics.checkNotNullParameter(offer, "offer");
        this.offer = offer;
    }

    public static /* synthetic */ StartOfferDetails copy$default(StartOfferDetails startOfferDetails, Offer offer, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            offer = startOfferDetails.offer;
        }
        return startOfferDetails.copy(offer);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Offer getOffer() {
        return this.offer;
    }

    public final StartOfferDetails copy(Offer offer) {
        Intrinsics.checkNotNullParameter(offer, "offer");
        return new StartOfferDetails(offer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StartOfferDetails) && Intrinsics.areEqual(this.offer, ((StartOfferDetails) other).offer);
    }

    public final Offer getOffer() {
        return this.offer;
    }

    public int hashCode() {
        return this.offer.hashCode();
    }

    public String toString() {
        return "StartOfferDetails(offer=" + this.offer + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
