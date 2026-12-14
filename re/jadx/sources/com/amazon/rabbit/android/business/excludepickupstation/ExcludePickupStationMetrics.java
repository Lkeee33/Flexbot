package com.amazon.rabbit.android.business.excludepickupstation;

import com.amazon.rabbit.android.data.ptrs.model.TRPickupInstruction;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ExcludePickupStationMetrics.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/excludepickupstation/ExcludePickupStationMetrics;", "", "pickupStopSkipped", "", "stopId", "", "stopIndexInItinerary", "", "pickupInstructions", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TRPickupInstruction;", "stationPickupPinRendered", "uiComponent", "onRouteCleared", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ExcludePickupStationMetrics {
    void onRouteCleared();

    void pickupStopSkipped(String stopId, int stopIndexInItinerary, List<? extends TRPickupInstruction> pickupInstructions);

    void stationPickupPinRendered(String stopId, String uiComponent);
}
