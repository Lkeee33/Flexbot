package com.scandit.datacapture.barcode.internal.module.pick.capture;

import com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedObject;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodePickSession {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodePickSession {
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

        private native ArrayList<NativeTrackedObject> native_getAddedTrackedObjects(long j2);

        private native HashMap<Integer, NativeTrackedObject> native_getFilteredTrackedObjects(long j2);

        private native long native_getFrameSeqIdAndroid(long j2);

        private native HashSet<String> native_getPickedObjects(long j2);

        private native NativeBarcodePickPublicSession native_getPublicSession(long j2);

        private native ArrayList<Integer> native_getRemovedTrackedObjects(long j2);

        private native NativeBarcodePickScanningSession native_getScanningSession(long j2);

        private native HashSet<String> native_getToPickObjects(long j2);

        private native HashMap<Integer, NativeTrackedObject> native_getTrackedObjects(long j2);

        private native HashSet<String> native_getUndefinedObjects(long j2);

        private native ArrayList<NativeTrackedObject> native_getUpdatedTrackedObjects(long j2);

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickSession
        public ArrayList<NativeTrackedObject> getAddedTrackedObjects() {
            return native_getAddedTrackedObjects(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickSession
        public HashMap<Integer, NativeTrackedObject> getFilteredTrackedObjects() {
            return native_getFilteredTrackedObjects(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickSession
        public long getFrameSeqIdAndroid() {
            return native_getFrameSeqIdAndroid(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickSession
        public HashSet<String> getPickedObjects() {
            return native_getPickedObjects(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickSession
        public NativeBarcodePickPublicSession getPublicSession() {
            return native_getPublicSession(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickSession
        public ArrayList<Integer> getRemovedTrackedObjects() {
            return native_getRemovedTrackedObjects(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickSession
        public NativeBarcodePickScanningSession getScanningSession() {
            return native_getScanningSession(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickSession
        public HashSet<String> getToPickObjects() {
            return native_getToPickObjects(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickSession
        public HashMap<Integer, NativeTrackedObject> getTrackedObjects() {
            return native_getTrackedObjects(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickSession
        public HashSet<String> getUndefinedObjects() {
            return native_getUndefinedObjects(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickSession
        public ArrayList<NativeTrackedObject> getUpdatedTrackedObjects() {
            return native_getUpdatedTrackedObjects(this.nativeRef);
        }
    }

    public abstract ArrayList<NativeTrackedObject> getAddedTrackedObjects();

    public abstract HashMap<Integer, NativeTrackedObject> getFilteredTrackedObjects();

    public abstract long getFrameSeqIdAndroid();

    public abstract HashSet<String> getPickedObjects();

    public abstract NativeBarcodePickPublicSession getPublicSession();

    public abstract ArrayList<Integer> getRemovedTrackedObjects();

    public abstract NativeBarcodePickScanningSession getScanningSession();

    public abstract HashSet<String> getToPickObjects();

    public abstract HashMap<Integer, NativeTrackedObject> getTrackedObjects();

    public abstract HashSet<String> getUndefinedObjects();

    public abstract ArrayList<NativeTrackedObject> getUpdatedTrackedObjects();
}
