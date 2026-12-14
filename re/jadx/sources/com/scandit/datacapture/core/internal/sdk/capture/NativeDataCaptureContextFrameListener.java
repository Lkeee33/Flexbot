package com.scandit.datacapture.core.internal.sdk.capture;

import com.scandit.datacapture.core.internal.sdk.data.NativeFrameData;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeDataCaptureContextFrameListener {
    public abstract void onFrameProcessingFinished(NativeDataCaptureContext nativeDataCaptureContext, NativeFrameData nativeFrameData);

    public abstract void onFrameProcessingStarted(NativeDataCaptureContext nativeDataCaptureContext, NativeFrameData nativeFrameData);

    public abstract void onObservationStarted(NativeDataCaptureContext nativeDataCaptureContext);

    public abstract void onObservationStopped(NativeDataCaptureContext nativeDataCaptureContext);
}
