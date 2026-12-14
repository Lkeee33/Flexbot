package androidx.camera.core.imagecapture;

import android.os.HandlerThread;
import androidx.camera.core.ImageProxy;
import com.amazon.lastmile.error.reporting.ReactNativeActivityFlagImpl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TakePictureRequest$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ TakePictureRequest$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((TakePictureRequest) this.f$0).lambda$onResult$2((ImageProxy) this.f$1);
                break;
            default:
                ReactNativeActivityFlagImpl.scheduler$lambda$0$1((Runnable) this.f$0, (HandlerThread) this.f$1);
                break;
        }
    }
}
