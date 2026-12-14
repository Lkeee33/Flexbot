package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class ECLocationSnapper {

    public static final class CppProxy extends ECLocationSnapper {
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

        private native void native_checkSnapperAvailability(long j2, LatLngBounds latLngBounds, ECSnapDataSource eCSnapDataSource, ECSnapperAvailabilityCallback eCSnapperAvailabilityCallback);

        private native void native_initializeTraceSnappingState(long j2, ECSnapOptions eCSnapOptions, GPSLocation gPSLocation, ECSnapperAvailabilityCallback eCSnapperAvailabilityCallback);

        private native ECSnapperAvailabilityResult native_initializeTraceSnappingStateSync(long j2, ECSnapOptions eCSnapOptions, GPSLocation gPSLocation);

        private native void native_setExternalSnapperAPI(long j2, ECExternalSnapperAPI eCExternalSnapperAPI);

        private native void native_snapLocation(long j2, ECSnapRequest eCSnapRequest, ECSnapRequestCallback eCSnapRequestCallback);

        private native void native_snapLocationWithIncrementalTrace(long j2, GPSLocation gPSLocation, ECSnapRequestCallback eCSnapRequestCallback);

        private native ECSnapResponseResult native_snapLocationWithIncrementalTraceSync(long j2, GPSLocation gPSLocation);

        @Override // com.amazon.geo.client.navigation.ECLocationSnapper
        public void checkSnapperAvailability(LatLngBounds latLngBounds, ECSnapDataSource eCSnapDataSource, ECSnapperAvailabilityCallback eCSnapperAvailabilityCallback) {
            native_checkSnapperAvailability(this.nativeRef, latLngBounds, eCSnapDataSource, eCSnapperAvailabilityCallback);
        }

        @Override // com.amazon.geo.client.navigation.ECLocationSnapper
        public void initializeTraceSnappingState(ECSnapOptions eCSnapOptions, GPSLocation gPSLocation, ECSnapperAvailabilityCallback eCSnapperAvailabilityCallback) {
            native_initializeTraceSnappingState(this.nativeRef, eCSnapOptions, gPSLocation, eCSnapperAvailabilityCallback);
        }

        @Override // com.amazon.geo.client.navigation.ECLocationSnapper
        public ECSnapperAvailabilityResult initializeTraceSnappingStateSync(ECSnapOptions eCSnapOptions, GPSLocation gPSLocation) {
            return native_initializeTraceSnappingStateSync(this.nativeRef, eCSnapOptions, gPSLocation);
        }

        @Override // com.amazon.geo.client.navigation.ECLocationSnapper
        public void setExternalSnapperAPI(ECExternalSnapperAPI eCExternalSnapperAPI) {
            native_setExternalSnapperAPI(this.nativeRef, eCExternalSnapperAPI);
        }

        @Override // com.amazon.geo.client.navigation.ECLocationSnapper
        public void snapLocation(ECSnapRequest eCSnapRequest, ECSnapRequestCallback eCSnapRequestCallback) {
            native_snapLocation(this.nativeRef, eCSnapRequest, eCSnapRequestCallback);
        }

        @Override // com.amazon.geo.client.navigation.ECLocationSnapper
        public void snapLocationWithIncrementalTrace(GPSLocation gPSLocation, ECSnapRequestCallback eCSnapRequestCallback) {
            native_snapLocationWithIncrementalTrace(this.nativeRef, gPSLocation, eCSnapRequestCallback);
        }

        @Override // com.amazon.geo.client.navigation.ECLocationSnapper
        public ECSnapResponseResult snapLocationWithIncrementalTraceSync(GPSLocation gPSLocation) {
            return native_snapLocationWithIncrementalTraceSync(this.nativeRef, gPSLocation);
        }
    }

    public static native ECSnapOptions makeHmmSnapOptions(int i2);

    public abstract void checkSnapperAvailability(LatLngBounds latLngBounds, ECSnapDataSource eCSnapDataSource, ECSnapperAvailabilityCallback eCSnapperAvailabilityCallback);

    public abstract void initializeTraceSnappingState(ECSnapOptions eCSnapOptions, GPSLocation gPSLocation, ECSnapperAvailabilityCallback eCSnapperAvailabilityCallback);

    public abstract ECSnapperAvailabilityResult initializeTraceSnappingStateSync(ECSnapOptions eCSnapOptions, GPSLocation gPSLocation);

    public abstract void setExternalSnapperAPI(ECExternalSnapperAPI eCExternalSnapperAPI);

    public abstract void snapLocation(ECSnapRequest eCSnapRequest, ECSnapRequestCallback eCSnapRequestCallback);

    public abstract void snapLocationWithIncrementalTrace(GPSLocation gPSLocation, ECSnapRequestCallback eCSnapRequestCallback);

    public abstract ECSnapResponseResult snapLocationWithIncrementalTraceSync(GPSLocation gPSLocation);
}
