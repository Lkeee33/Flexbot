package com.scandit.datacapture.id.internal.module.data;

import com.scandit.datacapture.id.data.IdCaptureRegion;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeIdCaptureDocumentsSelection {

    @DjinniGenerated
    public static final class CppProxy extends NativeIdCaptureDocumentsSelection {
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

        private native HashMap<IdCaptureRegion, HashSet<NativeDocument>> native_getSelection(long j2);

        @Override // com.scandit.datacapture.id.internal.module.data.NativeIdCaptureDocumentsSelection
        public HashMap<IdCaptureRegion, HashSet<NativeDocument>> getSelection() {
            return native_getSelection(this.nativeRef);
        }
    }

    public static native NativeIdCaptureDocumentsSelection create(HashMap<IdCaptureRegion, HashSet<NativeDocument>> map);

    public abstract HashMap<IdCaptureRegion, HashSet<NativeDocument>> getSelection();
}
