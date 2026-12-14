package com.amazon.location.intelligence;

import com.amazon.location.model.DriverActivity;
import com.amazon.location.model.Location;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocationIntelligenceListener.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/location/intelligence/LocationIntelligenceListener;", "", "onDriverLocationChanged", "", "location", "Lcom/amazon/location/model/Location;", "onDriverActivityChanged", "activity", "Lcom/amazon/location/model/DriverActivity;", "LocationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LocationIntelligenceListener {
    void onDriverActivityChanged(DriverActivity activity);

    void onDriverLocationChanged(Location location);
}
