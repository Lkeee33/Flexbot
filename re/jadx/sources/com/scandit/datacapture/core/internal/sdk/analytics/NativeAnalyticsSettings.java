package com.scandit.datacapture.core.internal.sdk.analytics;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeAnalyticsSettings {

    @DjinniGenerated
    public static final class CppProxy extends NativeAnalyticsSettings {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final long nativeRef;

        private CppProxy(long j2) {
            new AtomicBoolean(false);
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);

        private native void native_setBoolProperty(long j2, String str, boolean z2);

        private native void native_setStringProperty(long j2, String str, String str2);

        @Override // com.scandit.datacapture.core.internal.sdk.analytics.NativeAnalyticsSettings
        public void setBoolProperty(String str, boolean z2) {
            native_setBoolProperty(this.nativeRef, str, z2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.analytics.NativeAnalyticsSettings
        public void setStringProperty(String str, String str2) {
            native_setStringProperty(this.nativeRef, str, str2);
        }
    }

    public static native NativeAnalyticsSettings create();

    public abstract void setBoolProperty(String str, boolean z2);

    public abstract void setStringProperty(String str, String str2);
}
