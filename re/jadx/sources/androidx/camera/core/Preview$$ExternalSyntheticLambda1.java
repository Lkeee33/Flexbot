package androidx.camera.core;

import androidx.work.impl.background.systemalarm.DelayMetCommandHandler;
import com.amazon.rabbit.android.presentation.scan.ItineraryListSearchBaseFragment;
import com.facebook.react.ReactDelegate;
import com.facebook.react.runtime.ReactInstance;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Preview$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ Preview$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((Preview) obj).notifyReset();
                break;
            case 1:
                ((DelayMetCommandHandler) obj).startWork();
                break;
            case 2:
                ((ItineraryListSearchBaseFragment) obj).initScanEvidenceContract();
                break;
            case 3:
                ReactDelegate.reload$lambda$0((ReactDelegate) obj);
                break;
            default:
                ReactInstance.initializeEagerTurboModules$lambda$3((ReactInstance) obj);
                break;
        }
    }
}
