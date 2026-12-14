package com.scandit.datacapture.id.internal.module.capture;

import com.scandit.datacapture.id.data.RejectionReason;
import com.scandit.datacapture.id.internal.module.data.NativeCapturedId;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeIdCaptureListener {
    public abstract void onIdCaptured(NativeIdCapture nativeIdCapture, NativeCapturedId nativeCapturedId);

    public abstract void onIdRejected(NativeIdCapture nativeIdCapture, NativeCapturedId nativeCapturedId, RejectionReason rejectionReason);
}
