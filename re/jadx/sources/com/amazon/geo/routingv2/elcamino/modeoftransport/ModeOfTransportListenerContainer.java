package com.amazon.geo.routingv2.elcamino.modeoftransport;

import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.geo.client.navigation.ParkingLocation;
import com.amazon.geo.client.navigation.TransporterActivityListener;
import com.amazon.geo.client.navigation.TransporterActivitySource;
import com.amazon.geo.client.navigation.TransporterActivityState;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModeOfTransportListenerContainer.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportListenerContainer;", "Lcom/amazon/geo/client/navigation/TransporterActivityListener;", "externalListener", "Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportListener;", "<init>", "(Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportListener;)V", "Ljava/lang/ref/WeakReference;", "getExternalListener", "()Ljava/lang/ref/WeakReference;", "parkingLocationWasSet", "", "location", "Lcom/amazon/geo/client/navigation/ParkingLocation;", "parkingLocationWasAdjusted", "priorLocation", "parkingLocationWasCleared", "source", "Lcom/amazon/geo/client/navigation/TransporterActivitySource;", "transporterActivityChanged", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/geo/client/navigation/TransporterActivityState;", "priorMode", "transporterActivityAdjusted", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ModeOfTransportListenerContainer extends TransporterActivityListener {
    private final WeakReference<ModeOfTransportListener> externalListener;

    public ModeOfTransportListenerContainer(ModeOfTransportListener externalListener) {
        Intrinsics.checkNotNullParameter(externalListener, "externalListener");
        this.externalListener = new WeakReference<>(externalListener);
    }

    public final WeakReference<ModeOfTransportListener> getExternalListener() {
        return this.externalListener;
    }

    @Override // com.amazon.geo.client.navigation.TransporterActivityListener
    public void parkingLocationWasAdjusted(ParkingLocation location, ParkingLocation priorLocation) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(priorLocation, "priorLocation");
        ModeOfTransportListener modeOfTransportListener = this.externalListener.get();
        if (modeOfTransportListener != null) {
            modeOfTransportListener.parkingLocationWasAdjusted(ModeOfTransportConversionsKt.toAndroidParkingLocation(location), ModeOfTransportConversionsKt.toAndroidParkingLocation(priorLocation));
        }
    }

    @Override // com.amazon.geo.client.navigation.TransporterActivityListener
    public void parkingLocationWasCleared(TransporterActivitySource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        ModeOfTransportListener modeOfTransportListener = this.externalListener.get();
        if (modeOfTransportListener != null) {
            modeOfTransportListener.parkingLocationWasCleared(ModeOfTransportConversionsKt.toAndroidModeOfTransportSource(source));
        }
    }

    @Override // com.amazon.geo.client.navigation.TransporterActivityListener
    public void parkingLocationWasSet(ParkingLocation location) {
        Intrinsics.checkNotNullParameter(location, "location");
        ModeOfTransportListener modeOfTransportListener = this.externalListener.get();
        if (modeOfTransportListener != null) {
            modeOfTransportListener.parkingLocationWasSet(ModeOfTransportConversionsKt.toAndroidParkingLocation(location));
        }
    }

    @Override // com.amazon.geo.client.navigation.TransporterActivityListener
    public void transporterActivityAdjusted(TransporterActivityState mode, TransporterActivityState priorMode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(priorMode, "priorMode");
        ModeOfTransportListener modeOfTransportListener = this.externalListener.get();
        if (modeOfTransportListener != null) {
            modeOfTransportListener.modeOfTransportAdjusted(ModeOfTransportConversionsKt.toAndroidModeOfTransportState(mode), ModeOfTransportConversionsKt.toAndroidModeOfTransportState(priorMode));
        }
    }

    @Override // com.amazon.geo.client.navigation.TransporterActivityListener
    public void transporterActivityChanged(TransporterActivityState mode, TransporterActivityState priorMode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(priorMode, "priorMode");
        ModeOfTransportListener modeOfTransportListener = this.externalListener.get();
        if (modeOfTransportListener != null) {
            modeOfTransportListener.modeOfTransportChanged(ModeOfTransportConversionsKt.toAndroidModeOfTransportState(mode), ModeOfTransportConversionsKt.toAndroidModeOfTransportState(priorMode));
        }
    }
}
