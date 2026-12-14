package org.webrtc;

import androidx.camera.core.SurfaceRequest;
import androidx.core.widget.ContentLoadingProgressBar;
import com.amazon.driversafety.rabbit.enforcement.atstopsummary.AtStopSummaryLoader;
import com.scandit.datacapture.core.internal.sdk.common.async.MainThreadHelperImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class RenderSynchronizer$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RenderSynchronizer$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RenderSynchronizer$$ExternalSyntheticLambda0(Function0 function0) {
        this.$r8$classId = 4;
        this.f$0 = (Lambda) function0;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((RenderSynchronizer) obj).lambda$registerListener$1();
                break;
            case 1:
                ((SurfaceRequest) obj).lambda$new$3();
                break;
            case 2:
                ((ContentLoadingProgressBar) obj).lambda$new$1();
                break;
            case 3:
                AtStopSummaryLoader.timeoutRunnable$lambda$0((AtStopSummaryLoader) obj);
                break;
            default:
                MainThreadHelperImpl.b((Lambda) obj);
                break;
        }
    }
}
