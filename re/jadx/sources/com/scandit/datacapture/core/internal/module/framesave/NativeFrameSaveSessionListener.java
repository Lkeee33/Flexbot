package com.scandit.datacapture.core.internal.module.framesave;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeFrameSaveSessionListener {
    public abstract void onFrameSaveFailure(NativeFrameSaveSession nativeFrameSaveSession, String str, long j2);

    public abstract void onFrameSaveSuccess(NativeFrameSaveSession nativeFrameSaveSession, String str, long j2);

    public abstract void onObservationStarted(NativeFrameSaveSession nativeFrameSaveSession);

    public abstract void onObservationStopped(NativeFrameSaveSession nativeFrameSaveSession);
}
