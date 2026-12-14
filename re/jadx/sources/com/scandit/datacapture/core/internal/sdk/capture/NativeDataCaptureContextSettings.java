package com.scandit.datacapture.core.internal.sdk.capture;

import com.scandit.datacapture.core.internal.sdk.analytics.NativeAnalyticsSettings;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeDataCaptureContextSettings {

    @DjinniGenerated
    public static final class CppProxy extends NativeDataCaptureContextSettings {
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

        private native NativeAnalyticsSettings native_getAnalyticsSettings(long j2);

        private native String native_getEnabledCpusBitset(long j2);

        private native int native_getNumberOfEngineThreads(long j2);

        private native void native_setAnalyticsSettings(long j2, NativeAnalyticsSettings nativeAnalyticsSettings);

        private native void native_setBoolProperty(long j2, String str, boolean z2);

        private native void native_setEnabledCpusBitset(long j2, String str);

        private native void native_setFloatProperty(long j2, String str, float f2);

        private native void native_setIntProperty(long j2, String str, int i2);

        private native void native_setNumberOfEngineThreads(long j2, int i2);

        private native void native_setStringProperty(long j2, String str, String str2);

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContextSettings
        public NativeAnalyticsSettings getAnalyticsSettings() {
            return native_getAnalyticsSettings(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContextSettings
        public String getEnabledCpusBitset() {
            return native_getEnabledCpusBitset(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContextSettings
        public int getNumberOfEngineThreads() {
            return native_getNumberOfEngineThreads(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContextSettings
        public void setAnalyticsSettings(NativeAnalyticsSettings nativeAnalyticsSettings) {
            native_setAnalyticsSettings(this.nativeRef, nativeAnalyticsSettings);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContextSettings
        public void setBoolProperty(String str, boolean z2) {
            native_setBoolProperty(this.nativeRef, str, z2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContextSettings
        public void setEnabledCpusBitset(String str) {
            native_setEnabledCpusBitset(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContextSettings
        public void setFloatProperty(String str, float f2) {
            native_setFloatProperty(this.nativeRef, str, f2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContextSettings
        public void setIntProperty(String str, int i2) {
            native_setIntProperty(this.nativeRef, str, i2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContextSettings
        public void setNumberOfEngineThreads(int i2) {
            native_setNumberOfEngineThreads(this.nativeRef, i2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContextSettings
        public void setStringProperty(String str, String str2) {
            native_setStringProperty(this.nativeRef, str, str2);
        }
    }

    public static native NativeDataCaptureContextSettings create();

    public abstract NativeAnalyticsSettings getAnalyticsSettings();

    public abstract String getEnabledCpusBitset();

    public abstract int getNumberOfEngineThreads();

    public abstract void setAnalyticsSettings(NativeAnalyticsSettings nativeAnalyticsSettings);

    public abstract void setBoolProperty(String str, boolean z2);

    public abstract void setEnabledCpusBitset(String str);

    public abstract void setFloatProperty(String str, float f2);

    public abstract void setIntProperty(String str, int i2);

    public abstract void setNumberOfEngineThreads(int i2);

    public abstract void setStringProperty(String str, String str2);
}
