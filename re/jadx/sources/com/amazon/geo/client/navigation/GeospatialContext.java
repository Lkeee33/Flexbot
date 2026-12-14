package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class GeospatialContext {

    public static final class CppProxy extends GeospatialContext {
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

        private native RegionManager native_getRegionManager(long j2);

        @Override // com.amazon.geo.client.navigation.GeospatialContext
        public RegionManager getRegionManager() {
            return native_getRegionManager(this.nativeRef);
        }
    }

    public static native GeospatialContext createGeospatialContext(RegionManager regionManager);

    public abstract RegionManager getRegionManager();
}
