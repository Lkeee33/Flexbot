package com.scandit.datacapture.id.internal.module.data;

import com.scandit.datacapture.core.common.geometry.Quadrilateral;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeLocalizedOnlyId {

    @DjinniGenerated
    public static final class CppProxy extends NativeLocalizedOnlyId {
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

        private native Quadrilateral native_getLocation(long j2);

        private native void native_setLocation(long j2, Quadrilateral quadrilateral);

        @Override // com.scandit.datacapture.id.internal.module.data.NativeLocalizedOnlyId
        public Quadrilateral getLocation() {
            return native_getLocation(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeLocalizedOnlyId
        public void setLocation(Quadrilateral quadrilateral) {
            native_setLocation(this.nativeRef, quadrilateral);
        }
    }

    public static native NativeLocalizedOnlyId create(NativeLocalizedIdType nativeLocalizedIdType);

    public abstract Quadrilateral getLocation();

    public abstract void setLocation(Quadrilateral quadrilateral);
}
