package com.amazon.geo.routingv2.elcamino.modeoftransport;

import com.amazon.location.model.modeoftransport.ModeOfTransportChangeStatus;
import com.amazon.location.model.modeoftransport.ParkingLocation;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ModeOfTransportManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J.\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000fH&J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportManager;", "", "currentModeOfTransport", "Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportState;", "getCurrentModeOfTransport", "()Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportState;", "userParkingLocation", "Lcom/amazon/location/model/modeoftransport/ParkingLocation;", "getUserParkingLocation", "()Lcom/amazon/location/model/modeoftransport/ParkingLocation;", "sendModeOfTransportEvent", "", "event", "Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportEvent;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lkotlin/Function2;", "Lcom/amazon/location/model/modeoftransport/ModeOfTransportChangeStatus;", "addListener", "", "listener", "Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportListener;", "removeListener", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ModeOfTransportManager {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void sendModeOfTransportEvent$default(ModeOfTransportManager modeOfTransportManager, ModeOfTransportEvent modeOfTransportEvent, Function2 function2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendModeOfTransportEvent");
        }
        if ((i2 & 2) != 0) {
            function2 = null;
        }
        modeOfTransportManager.sendModeOfTransportEvent(modeOfTransportEvent, function2);
    }

    boolean addListener(ModeOfTransportListener listener);

    ModeOfTransportState getCurrentModeOfTransport();

    ParkingLocation getUserParkingLocation();

    boolean removeListener(ModeOfTransportListener listener);

    void sendModeOfTransportEvent(ModeOfTransportEvent event, Function2<? super ModeOfTransportState, ? super ModeOfTransportChangeStatus, Unit> callback);
}
