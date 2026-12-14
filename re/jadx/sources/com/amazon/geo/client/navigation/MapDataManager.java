package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class MapDataManager {

    public static final class CppProxy extends MapDataManager {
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

        private native boolean native_IsMapPackReady(long j2, String str);

        private native boolean native_IsNavPackReady(long j2, String str);

        private native void native_SetMapPackReady(long j2, String str, boolean z2);

        private native void native_SetNavPackReady(long j2, String str, boolean z2);

        private native void native_addCellInRegion(long j2, String str, int i2, int i3, int i4, String str2);

        private native boolean native_registerMapDataMonitor(long j2, MapDataMonitor mapDataMonitor, String str);

        private native void native_removeCellFromRegion(long j2, String str, int i2, int i3, int i4);

        private native boolean native_unregisterMapDataMonitor(long j2, MapDataMonitor mapDataMonitor, String str);

        @Override // com.amazon.geo.client.navigation.MapDataManager
        public boolean IsMapPackReady(String str) {
            return native_IsMapPackReady(this.nativeRef, str);
        }

        @Override // com.amazon.geo.client.navigation.MapDataManager
        public boolean IsNavPackReady(String str) {
            return native_IsNavPackReady(this.nativeRef, str);
        }

        @Override // com.amazon.geo.client.navigation.MapDataManager
        public void SetMapPackReady(String str, boolean z2) {
            native_SetMapPackReady(this.nativeRef, str, z2);
        }

        @Override // com.amazon.geo.client.navigation.MapDataManager
        public void SetNavPackReady(String str, boolean z2) {
            native_SetNavPackReady(this.nativeRef, str, z2);
        }

        @Override // com.amazon.geo.client.navigation.MapDataManager
        public void addCellInRegion(String str, int i2, int i3, int i4, String str2) {
            native_addCellInRegion(this.nativeRef, str, i2, i3, i4, str2);
        }

        @Override // com.amazon.geo.client.navigation.MapDataManager
        public boolean registerMapDataMonitor(MapDataMonitor mapDataMonitor, String str) {
            return native_registerMapDataMonitor(this.nativeRef, mapDataMonitor, str);
        }

        @Override // com.amazon.geo.client.navigation.MapDataManager
        public void removeCellFromRegion(String str, int i2, int i3, int i4) {
            native_removeCellFromRegion(this.nativeRef, str, i2, i3, i4);
        }

        @Override // com.amazon.geo.client.navigation.MapDataManager
        public boolean unregisterMapDataMonitor(MapDataMonitor mapDataMonitor, String str) {
            return native_unregisterMapDataMonitor(this.nativeRef, mapDataMonitor, str);
        }
    }

    public static native MapDataManager createMapDataManager();

    public abstract boolean IsMapPackReady(String str);

    public abstract boolean IsNavPackReady(String str);

    public abstract void SetMapPackReady(String str, boolean z2);

    public abstract void SetNavPackReady(String str, boolean z2);

    public abstract void addCellInRegion(String str, int i2, int i3, int i4, String str2);

    public abstract boolean registerMapDataMonitor(MapDataMonitor mapDataMonitor, String str);

    public abstract void removeCellFromRegion(String str, int i2, int i3, int i4);

    public abstract boolean unregisterMapDataMonitor(MapDataMonitor mapDataMonitor, String str);
}
