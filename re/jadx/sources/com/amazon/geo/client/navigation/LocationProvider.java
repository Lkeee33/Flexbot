package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class LocationProvider {

    public static final class CppProxy extends LocationProvider {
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

        private native boolean native_addGpsListener(long j2, GpsListener gpsListener);

        private native boolean native_addHeadingListener(long j2, HeadingListener headingListener);

        private native boolean native_addLocationListener(long j2, LocationListener locationListener);

        private native boolean native_canProvideLocationsToPositionTracker(long j2);

        private native void native_checkRemoteConfig(long j2);

        private native ArrayList<AnnotatedLocations> native_getMatchingLocationTraces(long j2, LocationTraceFilterParams locationTraceFilterParams);

        private native ArrayList<GPSLocation> native_getRecentLocationTrace(long j2, int i2);

        private native ArrayList<GPSLocation> native_getRecentTransporterActivityLocationTrace(long j2, TransporterActivity transporterActivity, int i2, int i3);

        private native boolean native_isProviderPrimaryLocationSource(long j2);

        private native void native_provideHeadingUpdate(long j2, Heading heading);

        private native void native_provideLocationStatusUpdate(long j2, LocationStatusEvent locationStatusEvent);

        private native void native_provideLocationUpdate(long j2, GPSLocation gPSLocation);

        private native void native_provideLocationUpdateFromNavProvider(long j2, GPSLocation gPSLocation);

        private native boolean native_removeGpsListener(long j2, GpsListener gpsListener);

        private native boolean native_removeHeadingListener(long j2, HeadingListener headingListener);

        private native boolean native_removeLocationListener(long j2, LocationListener locationListener);

        private native void native_setIsPrimaryLocationSource(long j2, boolean z2);

        private native void native_updateTransporterActivityLocation(long j2, GPSLocation gPSLocation, TransporterActivity transporterActivity);

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public boolean addGpsListener(GpsListener gpsListener) {
            return native_addGpsListener(this.nativeRef, gpsListener);
        }

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public boolean addHeadingListener(HeadingListener headingListener) {
            return native_addHeadingListener(this.nativeRef, headingListener);
        }

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public boolean addLocationListener(LocationListener locationListener) {
            return native_addLocationListener(this.nativeRef, locationListener);
        }

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public boolean canProvideLocationsToPositionTracker() {
            return native_canProvideLocationsToPositionTracker(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public void checkRemoteConfig() {
            native_checkRemoteConfig(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public ArrayList<AnnotatedLocations> getMatchingLocationTraces(LocationTraceFilterParams locationTraceFilterParams) {
            return native_getMatchingLocationTraces(this.nativeRef, locationTraceFilterParams);
        }

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public ArrayList<GPSLocation> getRecentLocationTrace(int i2) {
            return native_getRecentLocationTrace(this.nativeRef, i2);
        }

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public ArrayList<GPSLocation> getRecentTransporterActivityLocationTrace(TransporterActivity transporterActivity, int i2, int i3) {
            return native_getRecentTransporterActivityLocationTrace(this.nativeRef, transporterActivity, i2, i3);
        }

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public boolean isProviderPrimaryLocationSource() {
            return native_isProviderPrimaryLocationSource(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public void provideHeadingUpdate(Heading heading) {
            native_provideHeadingUpdate(this.nativeRef, heading);
        }

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public void provideLocationStatusUpdate(LocationStatusEvent locationStatusEvent) {
            native_provideLocationStatusUpdate(this.nativeRef, locationStatusEvent);
        }

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public void provideLocationUpdate(GPSLocation gPSLocation) {
            native_provideLocationUpdate(this.nativeRef, gPSLocation);
        }

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public void provideLocationUpdateFromNavProvider(GPSLocation gPSLocation) {
            native_provideLocationUpdateFromNavProvider(this.nativeRef, gPSLocation);
        }

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public boolean removeGpsListener(GpsListener gpsListener) {
            return native_removeGpsListener(this.nativeRef, gpsListener);
        }

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public boolean removeHeadingListener(HeadingListener headingListener) {
            return native_removeHeadingListener(this.nativeRef, headingListener);
        }

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public boolean removeLocationListener(LocationListener locationListener) {
            return native_removeLocationListener(this.nativeRef, locationListener);
        }

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public void setIsPrimaryLocationSource(boolean z2) {
            native_setIsPrimaryLocationSource(this.nativeRef, z2);
        }

        @Override // com.amazon.geo.client.navigation.LocationProvider
        public void updateTransporterActivityLocation(GPSLocation gPSLocation, TransporterActivity transporterActivity) {
            native_updateTransporterActivityLocation(this.nativeRef, gPSLocation, transporterActivity);
        }
    }

    public static native ArrayList<GPSLocation> flattenAnnotatedLocationTrace(ArrayList<AnnotatedLocations> arrayList, int i2);

    public abstract boolean addGpsListener(GpsListener gpsListener);

    public abstract boolean addHeadingListener(HeadingListener headingListener);

    public abstract boolean addLocationListener(LocationListener locationListener);

    public abstract boolean canProvideLocationsToPositionTracker();

    public abstract void checkRemoteConfig();

    public abstract ArrayList<AnnotatedLocations> getMatchingLocationTraces(LocationTraceFilterParams locationTraceFilterParams);

    public abstract ArrayList<GPSLocation> getRecentLocationTrace(int i2);

    public abstract ArrayList<GPSLocation> getRecentTransporterActivityLocationTrace(TransporterActivity transporterActivity, int i2, int i3);

    public abstract boolean isProviderPrimaryLocationSource();

    public abstract void provideHeadingUpdate(Heading heading);

    public abstract void provideLocationStatusUpdate(LocationStatusEvent locationStatusEvent);

    public abstract void provideLocationUpdate(GPSLocation gPSLocation);

    public abstract void provideLocationUpdateFromNavProvider(GPSLocation gPSLocation);

    public abstract boolean removeGpsListener(GpsListener gpsListener);

    public abstract boolean removeHeadingListener(HeadingListener headingListener);

    public abstract boolean removeLocationListener(LocationListener locationListener);

    public abstract void setIsPrimaryLocationSource(boolean z2);

    public abstract void updateTransporterActivityLocation(GPSLocation gPSLocation, TransporterActivity transporterActivity);
}
