package org.maplibre.android.offline;

import com.amazon.geo.client.navigation.OnceTask;
import com.amazon.geo.client.navigation.TaskQueueIdentifier;
import com.amazon.geospatial.offline.elcamino.ECTaskScheduler;
import java.io.File;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class OfflineManager$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ OfflineManager$$ExternalSyntheticLambda1(Object obj, Object obj2, int i2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OfflineManager.mergeOfflineRegions$lambda$3$lambda$1((OfflineManager) this.f$0, (File) this.f$1, (OfflineManager.MergeOfflineRegionsCallback) this.f$2);
                break;
            default:
                ((ECTaskScheduler) this.f$0).executeOnce((OnceTask) this.f$1, (TaskQueueIdentifier) this.f$2);
                break;
        }
    }
}
