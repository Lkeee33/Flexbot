package androidx.camera.core;

import android.view.Surface;
import android.view.View;
import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.core.impl.CameraCaptureCallback;
import androidx.core.util.Consumer;
import com.amazon.rabbit.android.communication.brics.selectconversations.SelectConversationsView$1$1;
import com.amazon.rds.alert.RDSAlert;
import com.amazon.rds.toaster.RDSToaster;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SurfaceRequest$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ SurfaceRequest$$ExternalSyntheticLambda2(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                SurfaceRequest.lambda$provideSurface$4((Consumer) this.f$0, (Surface) this.f$1);
                break;
            case 1:
                ((Camera2CameraControlImpl) this.f$0).lambda$removeSessionCameraCaptureCallback$9((CameraCaptureCallback) this.f$1);
                break;
            case 2:
                SelectConversationsView$1$1.onChildViewAdded$lambda$0$0((View) this.f$0, (View) this.f$1);
                break;
            default:
                RDSToaster.AnonymousClass2.onAnimationEnd$lambda$0((RDSToaster) this.f$0, (RDSAlert) this.f$1);
                break;
        }
    }
}
