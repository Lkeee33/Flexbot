package org.webrtc;

import com.amazon.rabbit.android.presentation.scan.ScanditFragment;
import com.facebook.react.bridge.CatalystInstanceImpl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class SurfaceTextureHelper$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SurfaceTextureHelper$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((SurfaceTextureHelper) obj).lambda$returnTextureFrame$5();
                break;
            case 1:
                ((ScanditFragment) obj).lambda$onCreate$1();
                break;
            default:
                ((CatalystInstanceImpl) obj).lambda$onNativeException$4();
                break;
        }
    }
}
