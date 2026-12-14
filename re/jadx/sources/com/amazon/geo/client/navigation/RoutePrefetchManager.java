package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class RoutePrefetchManager {

    public static final class CppProxy extends RoutePrefetchManager {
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

        private native void native_createPrefetchRouteRequest(long j2, RouteRequest routeRequest);

        private native int native_getPrefetchRefreshCount(long j2);

        private native RouteRequest native_getPrefetchedRequest(long j2);

        private native GroundControlGetRouteAndGuidanceResponse native_getPrefetchedResponse(long j2);

        private native ApiDataSource native_getPrefetchedResponseSource(long j2);

        private native RoutePrefetchDisqualifyReason native_getRoutePrefetchDisqualifyReason(long j2);

        private native RoutePrefetchState native_getRoutePrefetchState(long j2);

        private native boolean native_isPrefetchRequestProcessed(long j2);

        private native boolean native_isPrefetchRequestValid(long j2, RouteRequest routeRequest);

        private native boolean native_isPrefetchedResponseAvailable(long j2);

        private native void native_prefetchRoutes(long j2, RouteRequest routeRequest, RoutePrefetchCallback routePrefetchCallback);

        private native void native_resetPrefetchData(long j2);

        private native void native_setPrefetchRequestProcessed(long j2, boolean z2);

        private native void native_stopPrefetchTimer(long j2);

        private native void native_updatePrefetchRequest(long j2);

        @Override // com.amazon.geo.client.navigation.RoutePrefetchManager
        public void createPrefetchRouteRequest(RouteRequest routeRequest) {
            native_createPrefetchRouteRequest(this.nativeRef, routeRequest);
        }

        @Override // com.amazon.geo.client.navigation.RoutePrefetchManager
        public int getPrefetchRefreshCount() {
            return native_getPrefetchRefreshCount(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.RoutePrefetchManager
        public RouteRequest getPrefetchedRequest() {
            return native_getPrefetchedRequest(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.RoutePrefetchManager
        public GroundControlGetRouteAndGuidanceResponse getPrefetchedResponse() {
            return native_getPrefetchedResponse(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.RoutePrefetchManager
        public ApiDataSource getPrefetchedResponseSource() {
            return native_getPrefetchedResponseSource(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.RoutePrefetchManager
        public RoutePrefetchDisqualifyReason getRoutePrefetchDisqualifyReason() {
            return native_getRoutePrefetchDisqualifyReason(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.RoutePrefetchManager
        public RoutePrefetchState getRoutePrefetchState() {
            return native_getRoutePrefetchState(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.RoutePrefetchManager
        public boolean isPrefetchRequestProcessed() {
            return native_isPrefetchRequestProcessed(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.RoutePrefetchManager
        public boolean isPrefetchRequestValid(RouteRequest routeRequest) {
            return native_isPrefetchRequestValid(this.nativeRef, routeRequest);
        }

        @Override // com.amazon.geo.client.navigation.RoutePrefetchManager
        public boolean isPrefetchedResponseAvailable() {
            return native_isPrefetchedResponseAvailable(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.RoutePrefetchManager
        public void prefetchRoutes(RouteRequest routeRequest, RoutePrefetchCallback routePrefetchCallback) {
            native_prefetchRoutes(this.nativeRef, routeRequest, routePrefetchCallback);
        }

        @Override // com.amazon.geo.client.navigation.RoutePrefetchManager
        public void resetPrefetchData() {
            native_resetPrefetchData(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.RoutePrefetchManager
        public void setPrefetchRequestProcessed(boolean z2) {
            native_setPrefetchRequestProcessed(this.nativeRef, z2);
        }

        @Override // com.amazon.geo.client.navigation.RoutePrefetchManager
        public void stopPrefetchTimer() {
            native_stopPrefetchTimer(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.RoutePrefetchManager
        public void updatePrefetchRequest() {
            native_updatePrefetchRequest(this.nativeRef);
        }
    }

    public abstract void createPrefetchRouteRequest(RouteRequest routeRequest);

    public abstract int getPrefetchRefreshCount();

    public abstract RouteRequest getPrefetchedRequest();

    public abstract GroundControlGetRouteAndGuidanceResponse getPrefetchedResponse();

    public abstract ApiDataSource getPrefetchedResponseSource();

    public abstract RoutePrefetchDisqualifyReason getRoutePrefetchDisqualifyReason();

    public abstract RoutePrefetchState getRoutePrefetchState();

    public abstract boolean isPrefetchRequestProcessed();

    public abstract boolean isPrefetchRequestValid(RouteRequest routeRequest);

    public abstract boolean isPrefetchedResponseAvailable();

    public abstract void prefetchRoutes(RouteRequest routeRequest, RoutePrefetchCallback routePrefetchCallback);

    public abstract void resetPrefetchData();

    public abstract void setPrefetchRequestProcessed(boolean z2);

    public abstract void stopPrefetchTimer();

    public abstract void updatePrefetchRequest();
}
