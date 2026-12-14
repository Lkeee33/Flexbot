package androidx.media3.common.util;

import androidx.camera.core.processing.DefaultSurfaceProcessor;
import com.facebook.react.devsupport.PausedInDebuggerOverlayDialogManager;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class Util$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ Util$$ExternalSyntheticLambda2(Object obj, Object obj2, int i2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Util.lambda$transformFutureAsync$2((ListenableFuture) this.f$0, (SettableFuture) this.f$1, (AsyncFunction) this.f$2);
                break;
            case 1:
                ((DefaultSurfaceProcessor) this.f$0).lambda$executeSafely$12((Runnable) this.f$1, (Runnable) this.f$2);
                break;
            default:
                PausedInDebuggerOverlayDialogManager.showPausedInDebuggerOverlay$lambda$3((PausedInDebuggerOverlayDialogManager) this.f$0, (String) this.f$1, (DevSupportManager.PausedInDebuggerOverlayCommandListener) this.f$2);
                break;
        }
    }
}
