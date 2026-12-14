package com.amazon.geospatial.offline.elcamino;

import com.amazon.geo.client.navigation.OnceTask;
import com.amazon.geo.client.navigation.TaskQueueIdentifier;
import com.amazon.rabbit.android.data.manager.ImageDownloadManagerImpl;
import com.amazon.rabbit.android.data.manager.ImageStatusAvailableListener;
import com.scandit.datacapture.core.internal.sdk.json.NativeJsonValue;
import com.scandit.datacapture.id.internal.module.isomdl.IsoMdlBleBackend$listener$1;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class ECTaskScheduler$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ ECTaskScheduler$$ExternalSyntheticLambda0(Object obj, Object obj2, int i2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ECTaskScheduler) this.f$0).executeOnce((OnceTask) this.f$1, (TaskQueueIdentifier) this.f$2);
                break;
            case 1:
                ImageDownloadManagerImpl.areImagesAvailable$lambda$1((Map) this.f$0, (ImageStatusAvailableListener) this.f$1, (ImageDownloadManagerImpl) this.f$2);
                break;
            default:
                IsoMdlBleBackend$listener$1.onJourneyStep$lambda$4((IsoMdlBleBackend$listener$1) this.f$0, (String) this.f$1, (NativeJsonValue) this.f$2);
                break;
        }
    }
}
