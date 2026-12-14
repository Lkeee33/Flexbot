package com.amazon.rabbit.android.data.deg;

import com.amazon.rabbit.itinerarycontract.ItineraryTransportRequest;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface ItineraryUpdateCallback {
    void onItineraryRefresh(boolean z2);

    void onUpdatedOffers(List<ItineraryTransportRequest> list);
}
