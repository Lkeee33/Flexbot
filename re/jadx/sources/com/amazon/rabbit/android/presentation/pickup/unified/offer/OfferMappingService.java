package com.amazon.rabbit.android.presentation.pickup.unified.offer;

import com.amazon.flex.scheduling.data.offer.model.WorkOffer;
import com.amazon.rabbit.android.presentation.pickup.unified.extensions.PresentOfferDelegate;
import kotlin.Metadata;

/* JADX INFO: compiled from: OfferMappingService.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/unified/offer/OfferMappingService;", "", "parseAndMapOffer", "Lcom/amazon/flex/scheduling/data/offer/model/WorkOffer;", "delegate", "Lcom/amazon/rabbit/android/presentation/pickup/unified/extensions/PresentOfferDelegate;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OfferMappingService {
    WorkOffer parseAndMapOffer(PresentOfferDelegate delegate);
}
