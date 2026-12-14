package com.scandit.datacapture.id.internal.module.data;

import com.scandit.datacapture.id.data.RegionSpecificSubtype;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeRegionSpecific {

    @DjinniGenerated
    public static final class CppProxy extends NativeRegionSpecific {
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

        private native RegionSpecificSubtype native_getSubtype(long j2);

        @Override // com.scandit.datacapture.id.internal.module.data.NativeRegionSpecific
        public NativeDocument asDocument() {
            return native_asDocument(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeRegionSpecific
        public RegionSpecificSubtype getSubtype() {
            return native_getSubtype(this.nativeRef);
        }
    }

    public static native NativeRegionSpecific create(RegionSpecificSubtype regionSpecificSubtype);

    public abstract NativeDocument asDocument();

    public abstract RegionSpecificSubtype getSubtype();
}
