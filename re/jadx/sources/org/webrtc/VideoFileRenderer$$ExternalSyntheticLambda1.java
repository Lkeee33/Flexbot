package org.webrtc;

import android.content.Context;
import com.amazon.rabbit.android.data.sync.SyncSchedulerImpl;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class VideoFileRenderer$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ VideoFileRenderer$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((VideoFileRenderer) this.f$0).lambda$release$2((CountDownLatch) this.f$1);
                break;
            default:
                ((SyncSchedulerImpl) this.f$0).lambda$scheduleSyncWithJitter$0((Context) this.f$1);
                break;
        }
    }
}
