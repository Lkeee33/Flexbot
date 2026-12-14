package androidx.camera.core.processing;

import com.amazon.rabbit.android.onroad.presentation.gotolocation.GoToLocationView;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.Iterator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SurfaceEdge$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SurfaceEdge$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((SurfaceEdge) obj).lambda$createSurfaceRequest$1();
                break;
            case 1:
                GoToLocationView.collapseBottomSheet$lambda$0((GoToLocationView) obj);
                break;
            default:
                final WorkInitializer workInitializer = (WorkInitializer) obj;
                workInitializer.guard.runCriticalSection(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer$$ExternalSyntheticLambda1
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object execute() {
                        WorkInitializer workInitializer2 = workInitializer;
                        Iterator<TransportContext> it = workInitializer2.store.loadActiveContexts().iterator();
                        while (it.hasNext()) {
                            workInitializer2.scheduler.schedule(it.next(), 1);
                        }
                        return null;
                    }
                });
                break;
        }
    }
}
