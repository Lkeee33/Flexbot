package com.scandit.datacapture.id.internal.module.data;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeDrivingLicenseDetails {

    @DjinniGenerated
    public static final class CppProxy extends NativeDrivingLicenseDetails {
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

        private native ArrayList<NativeDrivingLicenseCategory> native_getDrivingLicenseCategories(long j2);

        private native String native_getEndorsements(long j2);

        private native String native_getRestrictions(long j2);

        private native void native_setDrivingLicenseCategories(long j2, ArrayList<NativeDrivingLicenseCategory> arrayList);

        private native void native_setEndorsements(long j2, String str);

        private native void native_setRestrictions(long j2, String str);

        @Override // com.scandit.datacapture.id.internal.module.data.NativeDrivingLicenseDetails
        public ArrayList<NativeDrivingLicenseCategory> getDrivingLicenseCategories() {
            return native_getDrivingLicenseCategories(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeDrivingLicenseDetails
        public String getEndorsements() {
            return native_getEndorsements(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeDrivingLicenseDetails
        public String getRestrictions() {
            return native_getRestrictions(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeDrivingLicenseDetails
        public void setDrivingLicenseCategories(ArrayList<NativeDrivingLicenseCategory> arrayList) {
            native_setDrivingLicenseCategories(this.nativeRef, arrayList);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeDrivingLicenseDetails
        public void setEndorsements(String str) {
            native_setEndorsements(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeDrivingLicenseDetails
        public void setRestrictions(String str) {
            native_setRestrictions(this.nativeRef, str);
        }
    }

    public static native NativeDrivingLicenseDetails create();

    public static native NativeDrivingLicenseDetails createWithBlinkIdData(String str, String str2, String str3);

    public abstract ArrayList<NativeDrivingLicenseCategory> getDrivingLicenseCategories();

    public abstract String getEndorsements();

    public abstract String getRestrictions();

    public abstract void setDrivingLicenseCategories(ArrayList<NativeDrivingLicenseCategory> arrayList);

    public abstract void setEndorsements(String str);

    public abstract void setRestrictions(String str);
}
