package com.amazon.rabbit.android.itinerary.delegate;

import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryBridgeToWorkDelegate.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/delegate/ItineraryBridgeToWorkDelegate;", "", "<init>", "()V", "setUp", "", RabbitGeoStudioLaunchContext.MEDIA_BACKEND_HOST, "Lcom/amazon/rabbit/android/itinerary/delegate/ItineraryBridgeToWorkDelegate$Host;", "update", "Host", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItineraryBridgeToWorkDelegate {

    /* JADX INFO: compiled from: ItineraryBridgeToWorkDelegate.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/delegate/ItineraryBridgeToWorkDelegate$Host;", "", "registerBridgeToWorkClickListener", "", "setBridgeToWorkButtonText", "setBridgeToWorkVisibility", "visibility", "", "getBridgeToWorkVisibility", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Host {
        int getBridgeToWorkVisibility();

        void registerBridgeToWorkClickListener();

        void setBridgeToWorkButtonText();

        void setBridgeToWorkVisibility(int visibility);
    }

    public final void setUp(Host host) {
        Intrinsics.checkNotNullParameter(host, "host");
        host.registerBridgeToWorkClickListener();
        update(host);
    }

    public final void update(Host host) {
        Intrinsics.checkNotNullParameter(host, "host");
        int bridgeToWorkVisibility = host.getBridgeToWorkVisibility();
        host.setBridgeToWorkButtonText();
        host.setBridgeToWorkVisibility(bridgeToWorkVisibility);
    }
}
