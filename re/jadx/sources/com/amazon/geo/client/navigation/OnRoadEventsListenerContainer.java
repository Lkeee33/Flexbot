package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class OnRoadEventsListenerContainer {

    public static final class CppProxy extends OnRoadEventsListenerContainer {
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

        private native boolean native_addSafetyCuesListener(long j2, OnRoadSafetyCuesListener onRoadSafetyCuesListener);

        private native boolean native_addSpeedLimitListener(long j2, OnRoadSpeedLimitListener onRoadSpeedLimitListener);

        private native boolean native_removeSafetyCuesListener(long j2, OnRoadSafetyCuesListener onRoadSafetyCuesListener);

        private native boolean native_removeSpeedLimitListener(long j2, OnRoadSpeedLimitListener onRoadSpeedLimitListener);

        @Override // com.amazon.geo.client.navigation.OnRoadEventsListenerContainer
        public boolean addSafetyCuesListener(OnRoadSafetyCuesListener onRoadSafetyCuesListener) {
            return native_addSafetyCuesListener(this.nativeRef, onRoadSafetyCuesListener);
        }

        @Override // com.amazon.geo.client.navigation.OnRoadEventsListenerContainer
        public boolean addSpeedLimitListener(OnRoadSpeedLimitListener onRoadSpeedLimitListener) {
            return native_addSpeedLimitListener(this.nativeRef, onRoadSpeedLimitListener);
        }

        @Override // com.amazon.geo.client.navigation.OnRoadEventsListenerContainer
        public boolean removeSafetyCuesListener(OnRoadSafetyCuesListener onRoadSafetyCuesListener) {
            return native_removeSafetyCuesListener(this.nativeRef, onRoadSafetyCuesListener);
        }

        @Override // com.amazon.geo.client.navigation.OnRoadEventsListenerContainer
        public boolean removeSpeedLimitListener(OnRoadSpeedLimitListener onRoadSpeedLimitListener) {
            return native_removeSpeedLimitListener(this.nativeRef, onRoadSpeedLimitListener);
        }
    }

    public abstract boolean addSafetyCuesListener(OnRoadSafetyCuesListener onRoadSafetyCuesListener);

    public abstract boolean addSpeedLimitListener(OnRoadSpeedLimitListener onRoadSpeedLimitListener);

    public abstract boolean removeSafetyCuesListener(OnRoadSafetyCuesListener onRoadSafetyCuesListener);

    public abstract boolean removeSpeedLimitListener(OnRoadSpeedLimitListener onRoadSpeedLimitListener);
}
