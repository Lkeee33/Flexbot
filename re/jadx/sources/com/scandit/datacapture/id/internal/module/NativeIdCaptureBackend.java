package com.scandit.datacapture.id.internal.module;

import com.scandit.datacapture.core.internal.sdk.common.geometry.NativeImageBuffer;
import com.scandit.datacapture.id.internal.module.data.NativeCapturedId;
import com.scandit.datacapture.id.internal.module.data.NativeLocalizedOnlyId;
import com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeIdCaptureBackend {
    public abstract NativeIdCaptureBackendError getLastError();

    public abstract NativeIdCaptureIssue getLastIssue();

    public abstract NativeCapturedId getLastResult();

    public abstract NativeLocalizedOnlyId getLocalizedOnlyId();

    public abstract void processFrame(NativeImageBuffer nativeImageBuffer);

    public abstract void reset(boolean z2);

    public abstract void setDetectionOnlyMode(boolean z2);

    public abstract NativeIdCaptureBackendInitializationError updateSettings(NativeIdCaptureSettings nativeIdCaptureSettings);
}
