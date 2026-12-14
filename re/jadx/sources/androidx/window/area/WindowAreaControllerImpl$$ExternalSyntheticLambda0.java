package androidx.window.area;

import com.amazon.safeguard.rabbit.atstopsummary.AtStopSummaryView;
import com.swmansion.gesturehandler.core.PanGestureHandler;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class WindowAreaControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ WindowAreaControllerImpl$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                WindowAreaControllerImpl.presentContentOnWindowArea$lambda$2((WindowAreaPresentationSessionCallback) obj);
                break;
            case 1:
                AtStopSummaryView._init_$lambda$2((AtStopSummaryView) obj);
                break;
            default:
                ((PanGestureHandler) obj).activate(false);
                break;
        }
    }
}
