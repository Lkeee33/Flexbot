package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class TimerCallback {

    public static final class CppProxy extends TimerCallback {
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

        private native TimerClockType native_getClockType(long j2);

        private native void native_onTick(long j2, long j3);

        @Override // com.amazon.geo.client.navigation.TimerCallback
        public TimerClockType getClockType() {
            return native_getClockType(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.TimerCallback
        public void onTick(long j2) {
            native_onTick(this.nativeRef, j2);
        }
    }

    public abstract TimerClockType getClockType();

    public abstract void onTick(long j2);
}
