package com.scandit.datacapture.core.source;

import com.scandit.datacapture.core.data.FrameData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public interface FrameSourceListener {

    public static final class DefaultImpls {
        public static void onFrameOutput(FrameSourceListener frameSourceListener, FrameSource frameSource, FrameData frame) {
            Intrinsics.checkNotNullParameter(frameSource, "frameSource");
            Intrinsics.checkNotNullParameter(frame, "frame");
        }

        public static void onObservationStarted(FrameSourceListener frameSourceListener, FrameSource frameSource) {
            Intrinsics.checkNotNullParameter(frameSource, "frameSource");
        }

        public static void onObservationStopped(FrameSourceListener frameSourceListener, FrameSource frameSource) {
            Intrinsics.checkNotNullParameter(frameSource, "frameSource");
        }

        public static void onStateChanged(FrameSourceListener frameSourceListener, FrameSource frameSource, FrameSourceState newState) {
            Intrinsics.checkNotNullParameter(frameSource, "frameSource");
            Intrinsics.checkNotNullParameter(newState, "newState");
        }
    }

    void onFrameOutput(FrameSource frameSource, FrameData frameData);

    void onObservationStarted(FrameSource frameSource);

    void onObservationStopped(FrameSource frameSource);

    void onStateChanged(FrameSource frameSource, FrameSourceState frameSourceState);
}
