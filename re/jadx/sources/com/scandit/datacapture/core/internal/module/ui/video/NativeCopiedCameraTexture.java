package com.scandit.datacapture.core.internal.module.ui.video;

import com.scandit.datacapture.core.common.geometry.Size2;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeCopiedCameraTexture {

    @DjinniGenerated
    public static final class CppProxy extends NativeCopiedCameraTexture {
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

        private native int native_getTextureId(long j2);

        private native void native_releaseGlResources(long j2);

        private native void native_update(long j2, Size2 size2, int i2, ArrayList<Float> arrayList);

        @Override // com.scandit.datacapture.core.internal.module.ui.video.NativeCopiedCameraTexture
        public int getTextureId() {
            return native_getTextureId(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.video.NativeCopiedCameraTexture
        public void releaseGlResources() {
            native_releaseGlResources(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.video.NativeCopiedCameraTexture
        public void update(Size2 size2, int i2, ArrayList<Float> arrayList) {
            native_update(this.nativeRef, size2, i2, arrayList);
        }
    }

    public static native NativeCopiedCameraTexture create();

    public abstract int getTextureId();

    public abstract void releaseGlResources();

    public abstract void update(Size2 size2, int i2, ArrayList<Float> arrayList);
}
