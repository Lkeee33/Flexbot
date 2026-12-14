package com.scandit.datacapture.barcode.internal.module.pick.capture;

import com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedObject;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodePickPublicSession {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodePickPublicSession {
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

        private native HashSet<String> native_getAddedItems(long j2);

        private native HashSet<NativeTrackedObject> native_getAddedObjects(long j2);

        private native HashSet<String> native_getTrackedItems(long j2);

        private native HashSet<NativeTrackedObject> native_getTrackedObjects(long j2);

        private native String native_toJson(long j2);

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickPublicSession
        public HashSet<String> getAddedItems() {
            return native_getAddedItems(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickPublicSession
        public HashSet<NativeTrackedObject> getAddedObjects() {
            return native_getAddedObjects(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickPublicSession
        public HashSet<String> getTrackedItems() {
            return native_getTrackedItems(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickPublicSession
        public HashSet<NativeTrackedObject> getTrackedObjects() {
            return native_getTrackedObjects(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickPublicSession
        public String toJson() {
            return native_toJson(this.nativeRef);
        }
    }

    public abstract HashSet<String> getAddedItems();

    public abstract HashSet<NativeTrackedObject> getAddedObjects();

    public abstract HashSet<String> getTrackedItems();

    public abstract HashSet<NativeTrackedObject> getTrackedObjects();

    public abstract String toJson();
}
