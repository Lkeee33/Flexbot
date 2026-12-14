package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class SessionNavigationState {

    public static final class CppProxy extends SessionNavigationState {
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

        private native String native_getCurrentRouteId(long j2);

        private native ECRoadNetworkLocation native_getLastKnownSnappedLocation(long j2);

        private native ECRouteOriginSegments native_getLastKnownTraversedSegments(long j2);

        private native ElCaminoPlannedStop native_getPlannedStop(long j2);

        private native ElCaminoPlannedStop native_getPreviousPlannedStop(long j2);

        private native GPSLocation native_getPreviousPosition(long j2);

        private native String native_getPreviousRouteId(long j2);

        private native ArrayList<IMUData> native_getSensorDataCache(long j2, int i2);

        private native void native_receivedSensorData(long j2, SensorDataPackage sensorDataPackage);

        private native void native_receivedSensorDerivedEvent(long j2, SensorDerivedEvent sensorDerivedEvent);

        private native void native_resetLastKnownTraversedSegments(long j2);

        private native void native_resetPreviousPlannedStop(long j2);

        private native void native_setCurrentPlannedStopToPreviousPlannedStop(long j2);

        private native void native_setCurrentRouteId(long j2, String str);

        private native void native_setLastKnownSnappedLocation(long j2, ECRoadNetworkLocation eCRoadNetworkLocation);

        private native void native_setLastKnownTraversedSegment(long j2, long j3, String str);

        private native void native_setPreviousPlannedStop(long j2, ElCaminoPlannedStop elCaminoPlannedStop);

        private native void native_setPreviousPosition(long j2, GPSLocation gPSLocation);

        private native void native_setPreviousRouteId(long j2);

        private native void native_updateSensorDataCache(long j2, SensorDataPackage sensorDataPackage);

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public String getCurrentRouteId() {
            return native_getCurrentRouteId(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public ECRoadNetworkLocation getLastKnownSnappedLocation() {
            return native_getLastKnownSnappedLocation(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public ECRouteOriginSegments getLastKnownTraversedSegments() {
            return native_getLastKnownTraversedSegments(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public ElCaminoPlannedStop getPlannedStop() {
            return native_getPlannedStop(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public ElCaminoPlannedStop getPreviousPlannedStop() {
            return native_getPreviousPlannedStop(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public GPSLocation getPreviousPosition() {
            return native_getPreviousPosition(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public String getPreviousRouteId() {
            return native_getPreviousRouteId(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public ArrayList<IMUData> getSensorDataCache(int i2) {
            return native_getSensorDataCache(this.nativeRef, i2);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public void receivedSensorData(SensorDataPackage sensorDataPackage) {
            native_receivedSensorData(this.nativeRef, sensorDataPackage);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public void receivedSensorDerivedEvent(SensorDerivedEvent sensorDerivedEvent) {
            native_receivedSensorDerivedEvent(this.nativeRef, sensorDerivedEvent);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public void resetLastKnownTraversedSegments() {
            native_resetLastKnownTraversedSegments(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public void resetPreviousPlannedStop() {
            native_resetPreviousPlannedStop(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public void setCurrentPlannedStopToPreviousPlannedStop() {
            native_setCurrentPlannedStopToPreviousPlannedStop(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public void setCurrentRouteId(String str) {
            native_setCurrentRouteId(this.nativeRef, str);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public void setLastKnownSnappedLocation(ECRoadNetworkLocation eCRoadNetworkLocation) {
            native_setLastKnownSnappedLocation(this.nativeRef, eCRoadNetworkLocation);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public void setLastKnownTraversedSegment(long j2, String str) {
            native_setLastKnownTraversedSegment(this.nativeRef, j2, str);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public void setPreviousPlannedStop(ElCaminoPlannedStop elCaminoPlannedStop) {
            native_setPreviousPlannedStop(this.nativeRef, elCaminoPlannedStop);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public void setPreviousPosition(GPSLocation gPSLocation) {
            native_setPreviousPosition(this.nativeRef, gPSLocation);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public void setPreviousRouteId() {
            native_setPreviousRouteId(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.SessionNavigationState
        public void updateSensorDataCache(SensorDataPackage sensorDataPackage) {
            native_updateSensorDataCache(this.nativeRef, sensorDataPackage);
        }
    }

    public abstract String getCurrentRouteId();

    public abstract ECRoadNetworkLocation getLastKnownSnappedLocation();

    public abstract ECRouteOriginSegments getLastKnownTraversedSegments();

    public abstract ElCaminoPlannedStop getPlannedStop();

    public abstract ElCaminoPlannedStop getPreviousPlannedStop();

    public abstract GPSLocation getPreviousPosition();

    public abstract String getPreviousRouteId();

    public abstract ArrayList<IMUData> getSensorDataCache(int i2);

    public abstract void receivedSensorData(SensorDataPackage sensorDataPackage);

    public abstract void receivedSensorDerivedEvent(SensorDerivedEvent sensorDerivedEvent);

    public abstract void resetLastKnownTraversedSegments();

    public abstract void resetPreviousPlannedStop();

    public abstract void setCurrentPlannedStopToPreviousPlannedStop();

    public abstract void setCurrentRouteId(String str);

    public abstract void setLastKnownSnappedLocation(ECRoadNetworkLocation eCRoadNetworkLocation);

    public abstract void setLastKnownTraversedSegment(long j2, String str);

    public abstract void setPreviousPlannedStop(ElCaminoPlannedStop elCaminoPlannedStop);

    public abstract void setPreviousPosition(GPSLocation gPSLocation);

    public abstract void setPreviousRouteId();

    public abstract void updateSensorDataCache(SensorDataPackage sensorDataPackage);
}
