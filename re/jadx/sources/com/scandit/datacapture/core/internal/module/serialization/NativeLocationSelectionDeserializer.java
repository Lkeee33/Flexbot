package com.scandit.datacapture.core.internal.module.serialization;

import com.scandit.datacapture.core.internal.sdk.area.NativeLocationSelection;
import com.scandit.datacapture.core.internal.sdk.json.NativeJsonValue;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeLocationSelectionDeserializer {

    @DjinniGenerated
    public static final class CppProxy extends NativeLocationSelectionDeserializer {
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

        private native NativeLocationSelectionDeserializerHelper native_getHelper(long j2);

        private native ArrayList<String> native_getWarnings(long j2);

        private native NativeLocationSelection native_locationSelectionFromJson(long j2, NativeJsonValue nativeJsonValue);

        private native void native_setHelper(long j2, NativeLocationSelectionDeserializerHelper nativeLocationSelectionDeserializerHelper);

        @Override // com.scandit.datacapture.core.internal.module.serialization.NativeLocationSelectionDeserializer
        public NativeLocationSelectionDeserializerHelper getHelper() {
            return native_getHelper(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.serialization.NativeLocationSelectionDeserializer
        public ArrayList<String> getWarnings() {
            return native_getWarnings(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.serialization.NativeLocationSelectionDeserializer
        public NativeLocationSelection locationSelectionFromJson(NativeJsonValue nativeJsonValue) {
            return native_locationSelectionFromJson(this.nativeRef, nativeJsonValue);
        }

        @Override // com.scandit.datacapture.core.internal.module.serialization.NativeLocationSelectionDeserializer
        public void setHelper(NativeLocationSelectionDeserializerHelper nativeLocationSelectionDeserializerHelper) {
            native_setHelper(this.nativeRef, nativeLocationSelectionDeserializerHelper);
        }
    }

    public static native NativeLocationSelectionDeserializer create();

    public abstract NativeLocationSelectionDeserializerHelper getHelper();

    public abstract ArrayList<String> getWarnings();

    public abstract NativeLocationSelection locationSelectionFromJson(NativeJsonValue nativeJsonValue);

    public abstract void setHelper(NativeLocationSelectionDeserializerHelper nativeLocationSelectionDeserializerHelper);
}
