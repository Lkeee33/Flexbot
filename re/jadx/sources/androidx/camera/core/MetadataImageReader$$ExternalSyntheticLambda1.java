package androidx.camera.core;

import androidx.camera.core.impl.ImageReaderProxy;
import androidx.work.impl.StartStopToken;
import androidx.work.impl.background.greedy.TimeLimiter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MetadataImageReader$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ MetadataImageReader$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((MetadataImageReader) this.f$0).lambda$enqueueImageProxy$1((ImageReaderProxy.OnImageAvailableListener) this.f$1);
                break;
            default:
                TimeLimiter.track$lambda$0((TimeLimiter) this.f$0, (StartStopToken) this.f$1);
                break;
        }
    }
}
