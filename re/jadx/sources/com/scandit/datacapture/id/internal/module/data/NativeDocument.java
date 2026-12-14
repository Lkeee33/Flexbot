package com.scandit.datacapture.id.internal.module.data;

import com.scandit.datacapture.id.data.IdCaptureDocumentType;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeDocument {

    @DjinniGenerated
    public static final class CppProxy extends NativeDocument {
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

        private native NativeRegionSpecific native_asRegionSpecific(long j2);

        private native IdCaptureDocumentType native_getType(long j2);

        @Override // com.scandit.datacapture.id.internal.module.data.NativeDocument
        public NativeRegionSpecific asRegionSpecific() {
            return native_asRegionSpecific(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeDocument
        public IdCaptureDocumentType getType() {
            return native_getType(this.nativeRef);
        }
    }

    public abstract NativeRegionSpecific asRegionSpecific();

    public abstract IdCaptureDocumentType getType();
}
