package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class UtteranceLifecycleListener {

    public static final class CppProxy extends UtteranceLifecycleListener {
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

        private native void native_onUtteranceCompleted(long j2, String str);

        private native void native_onUtteranceFailed(long j2, String str, int i2);

        private native void native_onUtteranceInterrupted(long j2, String str, String str2);

        private native void native_onUtteranceStarted(long j2, String str);

        private native void native_setTtsEngine(long j2, String str);

        @Override // com.amazon.geo.client.navigation.UtteranceLifecycleListener
        public void onUtteranceCompleted(String str) {
            native_onUtteranceCompleted(this.nativeRef, str);
        }

        @Override // com.amazon.geo.client.navigation.UtteranceLifecycleListener
        public void onUtteranceFailed(String str, int i2) {
            native_onUtteranceFailed(this.nativeRef, str, i2);
        }

        @Override // com.amazon.geo.client.navigation.UtteranceLifecycleListener
        public void onUtteranceInterrupted(String str, String str2) {
            native_onUtteranceInterrupted(this.nativeRef, str, str2);
        }

        @Override // com.amazon.geo.client.navigation.UtteranceLifecycleListener
        public void onUtteranceStarted(String str) {
            native_onUtteranceStarted(this.nativeRef, str);
        }

        @Override // com.amazon.geo.client.navigation.UtteranceLifecycleListener
        public void setTtsEngine(String str) {
            native_setTtsEngine(this.nativeRef, str);
        }
    }

    public abstract void onUtteranceCompleted(String str);

    public abstract void onUtteranceFailed(String str, int i2);

    public abstract void onUtteranceInterrupted(String str, String str2);

    public abstract void onUtteranceStarted(String str);

    public abstract void setTtsEngine(String str);
}
