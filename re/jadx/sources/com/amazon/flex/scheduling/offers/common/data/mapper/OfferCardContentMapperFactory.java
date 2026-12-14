package com.amazon.flex.scheduling.offers.common.data.mapper;

import com.amazon.flex.scheduling.data.offer.model.Offer;
import com.amazon.flex.scheduling.reservations.workschedule.data.ScheduledAssignmentModel;
import kotlin.Metadata;

/* JADX INFO: compiled from: OfferCardContentMapperFactory.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapperFactory;", "", "getMapperForModel", "Lcom/amazon/flex/scheduling/offers/common/data/mapper/OfferCardContentMapper;", "offer", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "assignmentModel", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/ScheduledAssignmentModel;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OfferCardContentMapperFactory {
    OfferCardContentMapper getMapperForModel(Offer offer);

    OfferCardContentMapper getMapperForModel(ScheduledAssignmentModel assignmentModel);
}
