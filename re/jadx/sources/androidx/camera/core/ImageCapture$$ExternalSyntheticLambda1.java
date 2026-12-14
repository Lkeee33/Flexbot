package androidx.camera.core;

import androidx.work.WorkerParameters;
import androidx.work.impl.StartStopToken;
import androidx.work.impl.WorkLauncherImpl;
import com.scandit.datacapture.core.internal.module.ui.hint.q;
import com.scandit.datacapture.core.internal.module.ui.hint.u;
import com.scandit.datacapture.core.internal.module.ui.hint.z;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ImageCapture$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ ImageCapture$$ExternalSyntheticLambda1(Object obj, Object obj2, int i2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ImageCapture) this.f$0).lambda$takePicture$1((Executor) this.f$1, (ImageCapture.OnImageCapturedCallback) this.f$2);
                break;
            case 1:
                WorkLauncherImpl.startWork$lambda$0((WorkLauncherImpl) this.f$0, (StartStopToken) this.f$1, (WorkerParameters.RuntimeExtras) this.f$2);
                break;
            default:
                z.a((q) this.f$0, (u) this.f$1, (z) this.f$2);
                break;
        }
    }
}
