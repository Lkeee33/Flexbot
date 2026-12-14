package com.scandit.datacapture.id.internal.module.data;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeDriverLicense {

    @DjinniGenerated
    public static final class CppProxy extends NativeDriverLicense {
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

        private native NativeDocument native_asDocument(long j2);

        @Override // com.scandit.datacapture.id.internal.module.data.NativeDriverLicense
        public NativeDocument asDocument() {
            return native_asDocument(this.nativeRef);
        }
    }

    public static native NativeDriverLicense create();

    public abstract NativeDocument asDocument();
}
