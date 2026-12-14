package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class TripPrefetchManager {

    public static final class CppProxy extends TripPrefetchManager {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private CppProxy(long j2) {
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);

        private native void native_createPrefetchTripRequest(long j2, RouteRequest routeRequest);

        private native GroundControlGetRouteAndGuidanceResponse native_getPrefetchedResponse(long j2, int i2);

        private native ApiDataSource native_getPrefetchedResponseSource(long j2, int i2);

        private native boolean native_isPrefetchRequestProcessed(long j2, int i2);

        private native boolean native_isPrefetchRequestValid(long j2, RouteRequest routeRequest);

        private native boolean native_isPrefetchedResponseAvailable(long j2, int i2);

        private native void native_prefetchTrip(long j2, PrefetchStore prefetchStore, TripPrefetchCallback tripPrefetchCallback);

        private native void native_resetPrefetchData(long j2);

        private native void native_setPrefetchRequestProcessed(long j2, int i2, boolean z2);

        @Override // com.amazon.geo.client.navigation.TripPrefetchManager
        public void createPrefetchTripRequest(RouteRequest routeRequest) {
            native_createPrefetchTripRequest(this.nativeRef, routeRequest);
        }

        @Override // com.amazon.geo.client.navigation.TripPrefetchManager
        public GroundControlGetRouteAndGuidanceResponse getPrefetchedResponse(int i2) {
            return native_getPrefetchedResponse(this.nativeRef, i2);
        }

        @Override // com.amazon.geo.client.navigation.TripPrefetchManager
        public ApiDataSource getPrefetchedResponseSource(int i2) {
            return native_getPrefetchedResponseSource(this.nativeRef, i2);
        }

        @Override // com.amazon.geo.client.navigation.TripPrefetchManager
        public boolean isPrefetchRequestProcessed(int i2) {
            return native_isPrefetchRequestProcessed(this.nativeRef, i2);
        }

        @Override // com.amazon.geo.client.navigation.TripPrefetchManager
        public boolean isPrefetchRequestValid(RouteRequest routeRequest) {
            return native_isPrefetchRequestValid(this.nativeRef, routeRequest);
        }

        @Override // com.amazon.geo.client.navigation.TripPrefetchManager
        public boolean isPrefetchedResponseAvailable(int i2) {
            return native_isPrefetchedResponseAvailable(this.nativeRef, i2);
        }

        @Override // com.amazon.geo.client.navigation.TripPrefetchManager
        public void prefetchTrip(PrefetchStore prefetchStore, TripPrefetchCallback tripPrefetchCallback) {
            native_prefetchTrip(this.nativeRef, prefetchStore, tripPrefetchCallback);
        }

        @Override // com.amazon.geo.client.navigation.TripPrefetchManager
        public void resetPrefetchData() {
            native_resetPrefetchData(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.TripPrefetchManager
        public void setPrefetchRequestProcessed(int i2, boolean z2) {
            native_setPrefetchRequestProcessed(this.nativeRef, i2, z2);
        }
    }

    public abstract void createPrefetchTripRequest(RouteRequest routeRequest);

    public abstract GroundControlGetRouteAndGuidanceResponse getPrefetchedResponse(int i2);

    public abstract ApiDataSource getPrefetchedResponseSource(int i2);

    public abstract boolean isPrefetchRequestProcessed(int i2);

    public abstract boolean isPrefetchRequestValid(RouteRequest routeRequest);

    public abstract boolean isPrefetchedResponseAvailable(int i2);

    public abstract void prefetchTrip(PrefetchStore prefetchStore, TripPrefetchCallback tripPrefetchCallback);

    public abstract void resetPrefetchData();

    public abstract void setPrefetchRequestProcessed(int i2, boolean z2);
}
