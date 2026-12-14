package com.amazon.flex.scheduling.offers.offerlist.external;

import com.amazon.flex.scheduling.shared.models.DataFailure;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActivityToRouterCommunication.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/external/ActivityToRouterCommunication;", "", "onOfferDetailsActivityResult", "", "needsRefresh", "", "offerDetailsAction", "Lcom/amazon/flex/scheduling/offers/offerlist/external/OfferDetailsAction;", "offerFailure", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "onFilterDetailsActivityResult", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ActivityToRouterCommunication {

    /* JADX INFO: compiled from: ActivityToRouterCommunication.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void onOfferDetailsActivityResult$default(ActivityToRouterCommunication activityToRouterCommunication, boolean z2, OfferDetailsAction offerDetailsAction, DataFailure dataFailure, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onOfferDetailsActivityResult");
        }
        if ((i2 & 4) != 0) {
            dataFailure = null;
        }
        activityToRouterCommunication.onOfferDetailsActivityResult(z2, offerDetailsAction, dataFailure);
    }

    void onFilterDetailsActivityResult(boolean needsRefresh);

    void onOfferDetailsActivityResult(boolean needsRefresh, OfferDetailsAction offerDetailsAction, DataFailure offerFailure);
}
