package androidx.camera.core.impl;

import android.widget.EditText;
import com.amazon.rabbit.platform.authentication.ui.brics.challengeverification.ChallengeVerificationView;
import com.withpersona.sdk2.inquiry.governmentid.cameraScreen.BasicGovIdCaptureViewController;
import com.withpersona.sdk2.inquiry.governmentid.databinding.Pi2GovernmentidCameraBinding;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DeferrableSurface$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ DeferrableSurface$$ExternalSyntheticLambda2(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((DeferrableSurface) this.f$0).lambda$new$2((String) this.f$1);
                break;
            case 1:
                ChallengeVerificationView.setEditTextOnTouchListenerToPreventUserFromPlacingCursorWhenInputHasText$lambda$0$0((ChallengeVerificationView) this.f$0, (EditText) this.f$1);
                break;
            default:
                BasicGovIdCaptureViewController.playExpandAnimation$lambda$33$lambda$32((Pi2GovernmentidCameraBinding) this.f$0, (BasicGovIdCaptureViewController) this.f$1);
                break;
        }
    }
}
