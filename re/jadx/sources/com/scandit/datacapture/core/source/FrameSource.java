package com.scandit.datacapture.core.source;

import com.scandit.datacapture.core.common.async.Callback;
import com.scandit.datacapture.core.internal.module.source.NativeFrameSource;

/* JADX INFO: loaded from: classes19.dex */
public interface FrameSource {

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void switchToDesiredState$default(FrameSource frameSource, FrameSourceState frameSourceState, Callback callback, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: switchToDesiredState");
            }
            if ((i2 & 2) != 0) {
                callback = null;
            }
            frameSource.switchToDesiredState(frameSourceState, callback);
        }
    }

    NativeFrameSource _frameSourceImpl();

    void addListener(FrameSourceListener frameSourceListener);

    FrameSourceState getCurrentState();

    FrameSourceState getDesiredState();

    void removeListener(FrameSourceListener frameSourceListener);

    void switchToDesiredState(FrameSourceState frameSourceState, Callback<? super Boolean> callback);
}
