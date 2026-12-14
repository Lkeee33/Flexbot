package com.scandit.datacapture.id.internal.module.capture;

import com.scandit.datacapture.core.internal.sdk.capture.NativeFeedback;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeIdCaptureFeedback {

    @DjinniGenerated
    public static final class CppProxy extends NativeIdCaptureFeedback {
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

        private native void native_emit(long j2, NativeIdCaptureFeedbackAction nativeIdCaptureFeedbackAction);

        private native void native_registerFeedbackForAction(long j2, NativeFeedback nativeFeedback, NativeIdCaptureFeedbackAction nativeIdCaptureFeedbackAction);

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeIdCaptureFeedback
        public void emit(NativeIdCaptureFeedbackAction nativeIdCaptureFeedbackAction) {
            native_emit(this.nativeRef, nativeIdCaptureFeedbackAction);
        }

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeIdCaptureFeedback
        public void registerFeedbackForAction(NativeFeedback nativeFeedback, NativeIdCaptureFeedbackAction nativeIdCaptureFeedbackAction) {
            native_registerFeedbackForAction(this.nativeRef, nativeFeedback, nativeIdCaptureFeedbackAction);
        }
    }

    public static native NativeIdCaptureFeedback create();

    public abstract void emit(NativeIdCaptureFeedbackAction nativeIdCaptureFeedbackAction);

    public abstract void registerFeedbackForAction(NativeFeedback nativeFeedback, NativeIdCaptureFeedbackAction nativeIdCaptureFeedbackAction);
}
