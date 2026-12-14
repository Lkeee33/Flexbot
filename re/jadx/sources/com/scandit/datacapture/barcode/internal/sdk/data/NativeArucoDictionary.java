package com.scandit.datacapture.barcode.internal.sdk.data;

import com.scandit.datacapture.barcode.data.ArucoDictionaryPreset;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeArucoDictionary {

    @DjinniGenerated
    public static final class CppProxy extends NativeArucoDictionary {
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
    }

    public static native NativeArucoDictionary createWithMarkers(int i2, ArrayList<NativeArucoMarker> arrayList);

    public static native NativeArucoDictionary fromPreset(ArucoDictionaryPreset arucoDictionaryPreset);
}
