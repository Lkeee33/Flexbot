package com.amazon.flex.scheduling.offers.offerdetails;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.data.offer.model.Offer;
import com.amazon.flex.scheduling.data.offer.model.WorkOffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferDetailsViewModel.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R$\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/OfferHolder;", "", "<init>", "()V", "_offer", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "_workOffer", "Lcom/amazon/flex/scheduling/data/offer/model/WorkOffer;", "value", "offer", "getOffer", "()Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "setOffer", "(Lcom/amazon/flex/scheduling/data/offer/model/Offer;)V", "workOffer", "getWorkOffer", "()Lcom/amazon/flex/scheduling/data/offer/model/WorkOffer;", "setWorkOffer", "(Lcom/amazon/flex/scheduling/data/offer/model/WorkOffer;)V", "isOfferInitialized", "", "isWorkOfferInitialized", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OfferHolder {
    public static final int $stable = 8;
    private Offer _offer;
    private WorkOffer _workOffer;

    public final Offer getOffer() {
        Offer offer = this._offer;
        if (offer != null) {
            return offer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("_offer");
        return null;
    }

    public final WorkOffer getWorkOffer() {
        WorkOffer workOffer = this._workOffer;
        if (workOffer != null) {
            return workOffer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("_workOffer");
        return null;
    }

    public final boolean isOfferInitialized() {
        return this._offer != null;
    }

    public final boolean isWorkOfferInitialized() {
        return this._workOffer != null;
    }

    public final void setOffer(Offer value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._offer = value;
    }

    public final void setWorkOffer(WorkOffer value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._workOffer = value;
    }
}
