package androidx.camera.core.imagecapture;

import com.withpersona.sdk2.inquiry.selfie.cameraScreen.BasicSelfieCaptureViewController;
import com.withpersona.sdk2.inquiry.selfie.databinding.Pi2SelfieCameraBinding;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TakePictureManager$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ TakePictureManager$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((TakePictureManager) this.f$0).lambda$trackCurrentRequests$1((RequestWithCallback) this.f$1);
                break;
            default:
                BasicSelfieCaptureViewController.bind$lambda$9$lambda$7((BasicSelfieCaptureViewController) this.f$0, (Pi2SelfieCameraBinding) this.f$1);
                break;
        }
    }
}
