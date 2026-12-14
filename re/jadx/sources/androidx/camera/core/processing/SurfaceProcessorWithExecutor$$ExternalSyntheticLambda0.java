package androidx.camera.core.processing;

import androidx.camera.core.SurfaceRequest;
import com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerActivity;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SurfaceProcessorWithExecutor$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ SurfaceProcessorWithExecutor$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((SurfaceProcessorWithExecutor) this.f$0).lambda$onInputSurface$0((SurfaceRequest) this.f$1);
                break;
            default:
                GuidedNonAmazonLockerActivity.loadStopData$lambda$0((GuidedNonAmazonLockerActivity) this.f$0, (Function2) this.f$1);
                break;
        }
    }
}
