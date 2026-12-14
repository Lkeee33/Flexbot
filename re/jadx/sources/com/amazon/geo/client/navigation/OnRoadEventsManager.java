package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class OnRoadEventsManager {

    public static final class CppProxy extends OnRoadEventsManager {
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

        private native void native_checkLocation(long j2, OnRoadEventType onRoadEventType, GPSLocation gPSLocation, ArrayList<GPSLocation> arrayList, TransporterVehicle transporterVehicle, OnRoadEventsLocationCallback onRoadEventsLocationCallback);

        private native OnRoadSafetyStatus native_getCurrentSafetyStatus(long j2);

        private native OnRoadSpeedLimitStatus native_getCurrentSpeedLimitStatus(long j2);

        private native TransporterVehicle native_getCurrentVehicle(long j2);

        private native OnRoadEventsListenerContainer native_getListenerContainer(long j2);

        private native void native_setCurrentVehicle(long j2, TransporterVehicle transporterVehicle);

        private native void native_updateLocation(long j2, GPSLocation gPSLocation);

        @Override // com.amazon.geo.client.navigation.OnRoadEventsManager
        public void checkLocation(OnRoadEventType onRoadEventType, GPSLocation gPSLocation, ArrayList<GPSLocation> arrayList, TransporterVehicle transporterVehicle, OnRoadEventsLocationCallback onRoadEventsLocationCallback) {
            native_checkLocation(this.nativeRef, onRoadEventType, gPSLocation, arrayList, transporterVehicle, onRoadEventsLocationCallback);
        }

        @Override // com.amazon.geo.client.navigation.OnRoadEventsManager
        public OnRoadSafetyStatus getCurrentSafetyStatus() {
            return native_getCurrentSafetyStatus(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.OnRoadEventsManager
        public OnRoadSpeedLimitStatus getCurrentSpeedLimitStatus() {
            return native_getCurrentSpeedLimitStatus(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.OnRoadEventsManager
        public TransporterVehicle getCurrentVehicle() {
            return native_getCurrentVehicle(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.OnRoadEventsManager
        public OnRoadEventsListenerContainer getListenerContainer() {
            return native_getListenerContainer(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.OnRoadEventsManager
        public void setCurrentVehicle(TransporterVehicle transporterVehicle) {
            native_setCurrentVehicle(this.nativeRef, transporterVehicle);
        }

        @Override // com.amazon.geo.client.navigation.OnRoadEventsManager
        public void updateLocation(GPSLocation gPSLocation) {
            native_updateLocation(this.nativeRef, gPSLocation);
        }
    }

    public abstract void checkLocation(OnRoadEventType onRoadEventType, GPSLocation gPSLocation, ArrayList<GPSLocation> arrayList, TransporterVehicle transporterVehicle, OnRoadEventsLocationCallback onRoadEventsLocationCallback);

    public abstract OnRoadSafetyStatus getCurrentSafetyStatus();

    public abstract OnRoadSpeedLimitStatus getCurrentSpeedLimitStatus();

    public abstract TransporterVehicle getCurrentVehicle();

    public abstract OnRoadEventsListenerContainer getListenerContainer();

    public abstract void setCurrentVehicle(TransporterVehicle transporterVehicle);

    public abstract void updateLocation(GPSLocation gPSLocation);
}
