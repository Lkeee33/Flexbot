package com.amazon.rabbit.android.data.manager;

import com.amazon.rabbit.android.business.tasks.getRelatedTrs.GetRelatedTrsRunnable;
import com.scandit.datacapture.id.internal.module.isomdl.IsoMdlBleBackend$listener$1;
import java.util.Set;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ImageDownloadManagerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ImageDownloadManagerImpl$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ImageDownloadManagerImpl) this.f$0).downloadImages((Set) this.f$1);
                break;
            case 1:
                ((GetRelatedTrsRunnable) this.f$0).lambda$onNetworkFailure$0((String) this.f$1);
                break;
            default:
                IsoMdlBleBackend$listener$1.onDataReceived$lambda$1((IsoMdlBleBackend$listener$1) this.f$0, (byte[]) this.f$1);
                break;
        }
    }
}
