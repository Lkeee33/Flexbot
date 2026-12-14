package com.scandit.datacapture.id.internal.module.serialization;

import com.scandit.datacapture.id.ui.IdLayoutLineStyle;
import com.scandit.datacapture.id.ui.IdLayoutStyle;
import com.scandit.datacapture.id.ui.TextHintPosition;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeIdEnumDeserializer {

    @DjinniGenerated
    public static final class CppProxy extends NativeIdEnumDeserializer {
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

    public static native IdLayoutLineStyle idLayoutLineStyleFromJsonString(String str);

    public static native IdLayoutStyle idLayoutStyleFromJsonString(String str);

    public static native TextHintPosition textHintPositionFromJsonString(String str);
}
