package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class GCSGeocoder {

    public static final class CppProxy extends GCSGeocoder {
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

        private native void native_getGeocode(long j2, String str, QueryAddress queryAddress, String str2, Integer num, GCSGeocoderCallback gCSGeocoderCallback);

        private native void native_getGeocodes(long j2, String str, ArrayList<QueryAddress> arrayList, String str2, GCSGeocoderCallback gCSGeocoderCallback);

        @Override // com.amazon.geo.client.navigation.GCSGeocoder
        public void getGeocode(String str, QueryAddress queryAddress, String str2, Integer num, GCSGeocoderCallback gCSGeocoderCallback) {
            native_getGeocode(this.nativeRef, str, queryAddress, str2, num, gCSGeocoderCallback);
        }

        @Override // com.amazon.geo.client.navigation.GCSGeocoder
        public void getGeocodes(String str, ArrayList<QueryAddress> arrayList, String str2, GCSGeocoderCallback gCSGeocoderCallback) {
            native_getGeocodes(this.nativeRef, str, arrayList, str2, gCSGeocoderCallback);
        }
    }

    public static native GCSGeocoder createGeocoder(Context context);

    public abstract void getGeocode(String str, QueryAddress queryAddress, String str2, Integer num, GCSGeocoderCallback gCSGeocoderCallback);

    public abstract void getGeocodes(String str, ArrayList<QueryAddress> arrayList, String str2, GCSGeocoderCallback gCSGeocoderCallback);
}
