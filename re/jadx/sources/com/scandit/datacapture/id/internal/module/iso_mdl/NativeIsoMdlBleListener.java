package com.scandit.datacapture.id.internal.module.iso_mdl;

import com.scandit.datacapture.core.internal.sdk.json.NativeJsonValue;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeIsoMdlBleListener {

    @DjinniGenerated
    public static final class CppProxy extends NativeIsoMdlBleListener {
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

        private native void native_onConnected(long j2);

        private native void native_onDataReceived(long j2, byte[] bArr);

        private native void native_onDisconnected(long j2);

        private native void native_onError(long j2, NativeIsoMdlBleError nativeIsoMdlBleError);

        private native void native_onJourneyStep(long j2, String str, NativeJsonValue nativeJsonValue);

        private native void native_onRequirementsChecked(long j2, boolean z2);

        @Override // com.scandit.datacapture.id.internal.module.iso_mdl.NativeIsoMdlBleListener
        public void onConnected() {
            native_onConnected(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.iso_mdl.NativeIsoMdlBleListener
        public void onDataReceived(byte[] bArr) {
            native_onDataReceived(this.nativeRef, bArr);
        }

        @Override // com.scandit.datacapture.id.internal.module.iso_mdl.NativeIsoMdlBleListener
        public void onDisconnected() {
            native_onDisconnected(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.iso_mdl.NativeIsoMdlBleListener
        public void onError(NativeIsoMdlBleError nativeIsoMdlBleError) {
            native_onError(this.nativeRef, nativeIsoMdlBleError);
        }

        @Override // com.scandit.datacapture.id.internal.module.iso_mdl.NativeIsoMdlBleListener
        public void onJourneyStep(String str, NativeJsonValue nativeJsonValue) {
            native_onJourneyStep(this.nativeRef, str, nativeJsonValue);
        }

        @Override // com.scandit.datacapture.id.internal.module.iso_mdl.NativeIsoMdlBleListener
        public void onRequirementsChecked(boolean z2) {
            native_onRequirementsChecked(this.nativeRef, z2);
        }
    }

    public abstract void onConnected();

    public abstract void onDataReceived(byte[] bArr);

    public abstract void onDisconnected();

    public abstract void onError(NativeIsoMdlBleError nativeIsoMdlBleError);

    public abstract void onJourneyStep(String str, NativeJsonValue nativeJsonValue);

    public abstract void onRequirementsChecked(boolean z2);
}
