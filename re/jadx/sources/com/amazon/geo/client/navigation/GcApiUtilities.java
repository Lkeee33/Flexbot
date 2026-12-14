package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class GcApiUtilities {
    public static final String GROUNDCONTROLEUENDPOINT = "https://gc-eu.amazon.com";
    public static final String GROUNDCONTROLEUGAMMAENDPOINT = "https://gc-eu-preprod.amazon.com";
    public static final String GROUNDCONTROLFEENDPOINT = "https://gc-fe.amazon.com";
    public static final String GROUNDCONTROLFEGAMMAENDPOINT = "https://gc-fe-preprod.amazon.com";
    public static final String GROUNDCONTROLINENDPOINT = "https://gc-in.amazon.com";
    public static final String GROUNDCONTROLINGAMMAENDPOINT = "https://gc-in-preprod.amazon.com";
    public static final String GROUNDCONTROLNAENDPOINT = "https://gc-na.amazon.com";
    public static final String GROUNDCONTROLNAGAMMAENDPOINT = "https://gc-na-preprod.amazon.com";
    public static final String GROUNDCONTROLUNIVERSALENDPOINT = "https://auto.navigation.maps.a2z.com";
    public static final String MEDASLISTREGIONSV3SERVICEPATH = "/regions/list/v3";
    public static final String MEDASREGIONARTIFACTSERVICEPATH = "/offline/artifacts";

    public static final class CppProxy extends GcApiUtilities {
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

        private native HashMap<String, String> native_baseRequestHeaders(long j2, String str);

        private native String native_getEndpointForCountry(long j2, String str, TargetEnvironment targetEnvironment);

        @Override // com.amazon.geo.client.navigation.GcApiUtilities
        public HashMap<String, String> baseRequestHeaders(String str) {
            return native_baseRequestHeaders(this.nativeRef, str);
        }

        @Override // com.amazon.geo.client.navigation.GcApiUtilities
        public String getEndpointForCountry(String str, TargetEnvironment targetEnvironment) {
            return native_getEndpointForCountry(this.nativeRef, str, targetEnvironment);
        }
    }

    public static native GcApiUtilities shared();

    public abstract HashMap<String, String> baseRequestHeaders(String str);

    public abstract String getEndpointForCountry(String str, TargetEnvironment targetEnvironment);
}
