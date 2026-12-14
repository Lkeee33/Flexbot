package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class MapPackManager {

    public static final class CppProxy extends MapPackManager {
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

        private native boolean native_clear(long j2, String str, String str2);

        private native boolean native_convert(long j2, String str, String str2);

        private native boolean native_registerMapPackMonitor(long j2, MapPackMonitor mapPackMonitor);

        @Override // com.amazon.geo.client.navigation.MapPackManager
        public boolean clear(String str, String str2) {
            return native_clear(this.nativeRef, str, str2);
        }

        @Override // com.amazon.geo.client.navigation.MapPackManager
        public boolean convert(String str, String str2) {
            return native_convert(this.nativeRef, str, str2);
        }

        @Override // com.amazon.geo.client.navigation.MapPackManager
        public boolean registerMapPackMonitor(MapPackMonitor mapPackMonitor) {
            return native_registerMapPackMonitor(this.nativeRef, mapPackMonitor);
        }
    }

    public static native MapPackManager createMapPackManager();

    public abstract boolean clear(String str, String str2);

    public abstract boolean convert(String str, String str2);

    public abstract boolean registerMapPackMonitor(MapPackMonitor mapPackMonitor);
}
