package com.amazon.flex.scheduling.currentrequests.data.mapper;

import com.amazon.flex.scheduling.data.offer.model.Offer;
import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.flex.scheduling.vegas.data.operation.RequestsHistoryQueryOperation;
import com.amazon.flex.scheduling.vegas.models.VegasFailure;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: OfferToVegasModelMapper.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\"\u0010\u0006\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\tH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/currentrequests/data/mapper/OfferToVegasModelMapper;", "", "mapOfferFailureToVegasFailure", "Lcom/amazon/flex/scheduling/vegas/models/VegasFailure;", "offerFailure", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "mapExclusiveOffersToVegasModels", "Lcom/amazon/flex/scheduling/vegas/data/operation/RequestsHistoryQueryOperation$RequestsHistoryResult;", "exclusiveOffers", "", "", "", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OfferToVegasModelMapper {
    RequestsHistoryQueryOperation.RequestsHistoryResult mapExclusiveOffersToVegasModels(Map<String, ? extends List<Offer>> exclusiveOffers);

    VegasFailure mapOfferFailureToVegasFailure(DataFailure offerFailure);
}
