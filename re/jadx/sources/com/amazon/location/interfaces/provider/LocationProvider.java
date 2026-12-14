package com.amazon.location.interfaces.provider;

import com.amazon.geostudio.sdk.adapter.NetworkAdapter;
import com.amazon.location.engine.source.AndroidProviderPriorityManager;
import com.amazon.location.interfaces.mock.LocationSystemStatusEvent;
import com.amazon.location.interfaces.mock.LocationSystemStatusListener;
import com.amazon.location.interfaces.mock.MockStatusListener;
import com.amazon.location.model.Location;
import com.amazon.rabbit.android.data.safety.telematics.alert.telemetryalertpayload.TelemetryAlertPayloadKey;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: LocationProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\u001a\u001b\u001cJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\fH\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0013H\u0017J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0013H\u0017J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001dÀ\u0006\u0001"}, d2 = {"Lcom/amazon/location/interfaces/provider/LocationProvider;", "", "addLocationUpdateListener", "", "listener", "Lcom/amazon/location/interfaces/provider/LocationProvider$OnLocationUpdatedListener;", "removeLocationUpdateListener", "getLocation", "Lcom/amazon/location/model/Location;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/location/interfaces/provider/LocationProvider$LocationRequestCallback;", "addMockStatusListener", "Lcom/amazon/location/interfaces/mock/LocationSystemStatusListener;", "removeMockStatusListener", "systemStatusEvents", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/amazon/location/interfaces/mock/LocationSystemStatusEvent;", "getSystemStatusEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/amazon/location/interfaces/mock/MockStatusListener;", "getInfoString", "", "attachProvider", "provider", "Lcom/amazon/location/interfaces/provider/LocationProviderSource;", "detachProvider", "OnLocationUpdatedListener", "LocationRequestCallback", "Provider", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LocationProvider {

    /* JADX INFO: compiled from: LocationProvider.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/amazon/location/interfaces/provider/LocationProvider$LocationRequestCallback;", "", "onLocationFetched", "", "location", "Lcom/amazon/location/model/Location;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface LocationRequestCallback {
        default void onLocationFetched(Location location) {
        }
    }

    /* JADX INFO: compiled from: LocationProvider.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/amazon/location/interfaces/provider/LocationProvider$OnLocationUpdatedListener;", "", "onLocationUpdate", "", "location", "Lcom/amazon/location/model/Location;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnLocationUpdatedListener {
        default void onLocationUpdate(Location location) {
            Intrinsics.checkNotNullParameter(location, "location");
        }
    }

    /* JADX INFO: compiled from: LocationProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/location/interfaces/provider/LocationProvider$Provider;", "", "providerString", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getProviderString", "()Ljava/lang/String;", "GPS", "FUSED", NetworkAdapter.NAMESPACE, "PASSIVE", "OTHER", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Provider {
        GPS(TelemetryAlertPayloadKey.GPS),
        FUSED(AndroidProviderPriorityManager.ProviderPriority.FUSED_PROVIDER),
        NETWORK("network"),
        PASSIVE("passive"),
        OTHER("OtherProvider");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String providerString;

        Provider(String str) {
            this.providerString = str;
        }

        public static EnumEntries<Provider> getEntries() {
            return $ENTRIES;
        }

        public final String getProviderString() {
            return this.providerString;
        }
    }

    static /* synthetic */ Location getLocation$default(LocationProvider locationProvider, LocationRequestCallback locationRequestCallback, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLocation");
        }
        if ((i2 & 1) != 0) {
            locationRequestCallback = null;
        }
        return locationProvider.getLocation(locationRequestCallback);
    }

    void addLocationUpdateListener(OnLocationUpdatedListener listener);

    default void addMockStatusListener(LocationSystemStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Deprecated
    default void addMockStatusListener(MockStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    default void attachProvider(LocationProviderSource provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    default void detachProvider(LocationProviderSource provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    default String getInfoString() {
        return "";
    }

    default Location getLocation(LocationRequestCallback callback) {
        return null;
    }

    default SharedFlow<LocationSystemStatusEvent> getSystemStatusEvents() {
        throw new NotImplementedError("An operation is not implemented: Placeholder only: override if your implementation needs this functionality");
    }

    void removeLocationUpdateListener(OnLocationUpdatedListener listener);

    default void removeMockStatusListener(LocationSystemStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Deprecated
    default void removeMockStatusListener(MockStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }
}
