package com.scandit.datacapture.id.internal.module.data;

import com.scandit.datacapture.core.internal.module.common.date.NativeDate;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeProfessionalDrivingPermit {

    @DjinniGenerated
    public static final class CppProxy extends NativeProfessionalDrivingPermit {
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

        private native ArrayList<String> native_getCodes(long j2);

        private native NativeDate native_getDateOfExpiry(long j2);

        private native void native_setCodes(long j2, ArrayList<String> arrayList);

        private native void native_setDateOfExpiry(long j2, NativeDate nativeDate);

        @Override // com.scandit.datacapture.id.internal.module.data.NativeProfessionalDrivingPermit
        public ArrayList<String> getCodes() {
            return native_getCodes(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeProfessionalDrivingPermit
        public NativeDate getDateOfExpiry() {
            return native_getDateOfExpiry(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeProfessionalDrivingPermit
        public void setCodes(ArrayList<String> arrayList) {
            native_setCodes(this.nativeRef, arrayList);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeProfessionalDrivingPermit
        public void setDateOfExpiry(NativeDate nativeDate) {
            native_setDateOfExpiry(this.nativeRef, nativeDate);
        }
    }

    public static native NativeProfessionalDrivingPermit create();

    public abstract ArrayList<String> getCodes();

    public abstract NativeDate getDateOfExpiry();

    public abstract void setCodes(ArrayList<String> arrayList);

    public abstract void setDateOfExpiry(NativeDate nativeDate);
}
