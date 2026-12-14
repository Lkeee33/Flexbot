package com.amazon.geo.routingv2.elcamino.modeoftransport;

import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.location.model.modeoftransport.ParkingLocation;
import kotlin.Metadata;

/* JADX INFO: compiled from: ModeOfTransportListener.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportListener;", "", "modeOfTransportChanged", "", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportState;", "priorMode", "modeOfTransportAdjusted", "parkingLocationWasSet", "location", "Lcom/amazon/location/model/modeoftransport/ParkingLocation;", "parkingLocationWasAdjusted", "priorLocation", "parkingLocationWasCleared", "source", "Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportSource;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ModeOfTransportListener {
    void modeOfTransportAdjusted(ModeOfTransportState mode, ModeOfTransportState priorMode);

    void modeOfTransportChanged(ModeOfTransportState mode, ModeOfTransportState priorMode);

    void parkingLocationWasAdjusted(ParkingLocation location, ParkingLocation priorLocation);

    void parkingLocationWasCleared(ModeOfTransportSource source);

    void parkingLocationWasSet(ParkingLocation location);
}
