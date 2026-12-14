package com.scandit.datacapture.core.internal.module.ui;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeSwipeToZoom {

    @DjinniGenerated
    public static final class CppProxy extends NativeSwipeToZoom {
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

        private native void native_addListener(long j2, NativeZoomGestureListener nativeZoomGestureListener);

        private native NativeZoomGesture native_asZoomGesture(long j2);

        private native String native_toJson(long j2);

        private native void native_triggerZoomIn(long j2);

        private native void native_triggerZoomOut(long j2);

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeSwipeToZoom
        public void addListener(NativeZoomGestureListener nativeZoomGestureListener) {
            native_addListener(this.nativeRef, nativeZoomGestureListener);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeSwipeToZoom
        public NativeZoomGesture asZoomGesture() {
            return native_asZoomGesture(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeSwipeToZoom
        public String toJson() {
            return native_toJson(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeSwipeToZoom
        public void triggerZoomIn() {
            native_triggerZoomIn(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeSwipeToZoom
        public void triggerZoomOut() {
            native_triggerZoomOut(this.nativeRef);
        }
    }

    public static native NativeSwipeToZoom create();

    public abstract void addListener(NativeZoomGestureListener nativeZoomGestureListener);

    public abstract NativeZoomGesture asZoomGesture();

    public abstract String toJson();

    public abstract void triggerZoomIn();

    public abstract void triggerZoomOut();
}
