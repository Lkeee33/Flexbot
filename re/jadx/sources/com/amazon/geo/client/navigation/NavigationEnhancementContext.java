package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class NavigationEnhancementContext {

    public static final class CppProxy extends NavigationEnhancementContext {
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

        private native EnhancementMessageProvider native_getEnhancementMessageProvider(long j2);

        private native EnhancementProvider native_getEnhancementProvider(long j2);

        @Override // com.amazon.geo.client.navigation.NavigationEnhancementContext
        public EnhancementMessageProvider getEnhancementMessageProvider() {
            return native_getEnhancementMessageProvider(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.NavigationEnhancementContext
        public EnhancementProvider getEnhancementProvider() {
            return native_getEnhancementProvider(this.nativeRef);
        }
    }

    public static native NavigationEnhancementContext create(EnhancementMessageProvider enhancementMessageProvider);

    public abstract EnhancementMessageProvider getEnhancementMessageProvider();

    public abstract EnhancementProvider getEnhancementProvider();
}
