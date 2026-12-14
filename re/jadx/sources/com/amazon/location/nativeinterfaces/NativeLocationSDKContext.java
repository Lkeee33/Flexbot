package com.amazon.location.nativeinterfaces;

import com.amazon.geo.routingv2.elcamino.modeoftransport.ModeOfTransportManager;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: NativeLocationSDKContext.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/amazon/location/nativeinterfaces/NativeLocationSDKContext;", "", "modeOfTransport", "Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportManager;", "getModeOfTransport", "()Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportManager;", ExecutionEventDaoConstants.COLUMN_LOCATION_PROVIDER, "Lcom/amazon/location/nativeinterfaces/NativeLocationProviderAdapter;", "getLocationProvider", "()Lcom/amazon/location/nativeinterfaces/NativeLocationProviderAdapter;", "inferredLocationProvider", "Lcom/amazon/location/nativeinterfaces/InferredLocationProvider;", "getInferredLocationProvider", "()Lcom/amazon/location/nativeinterfaces/InferredLocationProvider;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NativeLocationSDKContext {
    InferredLocationProvider getInferredLocationProvider();

    NativeLocationProviderAdapter getLocationProvider();

    ModeOfTransportManager getModeOfTransport();
}
