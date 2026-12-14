package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class EnhancementProvider {

    public static final class CppProxy extends EnhancementProvider {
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

        private native void native_addListener(long j2, EnhancementListener enhancementListener);

        private native void native_removeListener(long j2, EnhancementListener enhancementListener);

        @Override // com.amazon.geo.client.navigation.EnhancementProvider
        public void addListener(EnhancementListener enhancementListener) {
            native_addListener(this.nativeRef, enhancementListener);
        }

        @Override // com.amazon.geo.client.navigation.EnhancementProvider
        public void removeListener(EnhancementListener enhancementListener) {
            native_removeListener(this.nativeRef, enhancementListener);
        }
    }

    public abstract void addListener(EnhancementListener enhancementListener);

    public abstract void removeListener(EnhancementListener enhancementListener);
}
