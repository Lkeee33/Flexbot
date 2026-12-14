package org.maplibre.android.location.engine;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import timber.log.Timber;

/* JADX INFO: loaded from: classes21.dex */
public final class MapLibreFusedLocationEngineImpl extends AndroidLocationEngineImpl {
    private static final String TAG = "MapLibreLocationEngine";

    public static final class MapLibreLocationEngineCallbackTransport implements LocationListener {
        public final LocationEngineCallback<LocationEngineResult> callback;
        public Location currentBestLocation;

        public MapLibreLocationEngineCallbackTransport(LocationEngineCallback<LocationEngineResult> locationEngineCallback) {
            this.callback = locationEngineCallback;
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            if (Utils.isBetterLocation(location, this.currentBestLocation)) {
                this.currentBestLocation = location;
            }
            LocationEngineCallback<LocationEngineResult> locationEngineCallback = this.callback;
            if (locationEngineCallback != null) {
                locationEngineCallback.onSuccess(LocationEngineResult.create(this.currentBestLocation));
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            Timber.d(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("onProviderDisabled: ", str), new Object[0]);
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
            Timber.d(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("onProviderEnabled: ", str), new Object[0]);
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i2, Bundle bundle) {
            Timber.d(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("onStatusChanged: ", str), new Object[0]);
        }
    }
}
