package org.webrtc;

import android.webkit.PermissionRequest;
import com.amazon.rabbit.android.presentation.core.BaseAuthenticatedWebViewFragment;
import com.withpersona.sdk2.inquiry.selfie.cameraScreen.BasicSelfieCaptureViewController;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class VideoFileRenderer$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ VideoFileRenderer$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((VideoFileRenderer) obj).lambda$release$3();
                break;
            case 1:
                BaseAuthenticatedWebViewFragment.AnonymousClass4.onPermissionRequest$lambda$1((PermissionRequest) obj);
                break;
            default:
                ((BasicSelfieCaptureViewController) obj).isHintBodyAnimatingOut = false;
                break;
        }
    }
}
