package com.scandit.datacapture.id.internal.module.data;

import com.scandit.datacapture.core.internal.module.common.date.NativeDate;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeVehicleRestriction {

    @DjinniGenerated
    public static final class CppProxy extends NativeVehicleRestriction {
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

        private native NativeDate native_getDateOfIssue(long j2);

        private native String native_getVehicleCode(long j2);

        private native String native_getVehicleRestriction(long j2);

        private native void native_setDateOfIssue(long j2, NativeDate nativeDate);

        private native void native_setVehicleCode(long j2, String str);

        private native void native_setVehicleRestriction(long j2, String str);

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVehicleRestriction
        public NativeDate getDateOfIssue() {
            return native_getDateOfIssue(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVehicleRestriction
        public String getVehicleCode() {
            return native_getVehicleCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVehicleRestriction
        public String getVehicleRestriction() {
            return native_getVehicleRestriction(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVehicleRestriction
        public void setDateOfIssue(NativeDate nativeDate) {
            native_setDateOfIssue(this.nativeRef, nativeDate);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVehicleRestriction
        public void setVehicleCode(String str) {
            native_setVehicleCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVehicleRestriction
        public void setVehicleRestriction(String str) {
            native_setVehicleRestriction(this.nativeRef, str);
        }
    }

    public static native NativeVehicleRestriction create();

    public abstract NativeDate getDateOfIssue();

    public abstract String getVehicleCode();

    public abstract String getVehicleRestriction();

    public abstract void setDateOfIssue(NativeDate nativeDate);

    public abstract void setVehicleCode(String str);

    public abstract void setVehicleRestriction(String str);
}
