package org.webrtc;

import com.amazon.driversafety.telematics.DataCollection;
import com.amazon.driversafety.telematics.PositionWatcher;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class VideoSource$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ VideoSource$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((VideoSource) this.f$0).lambda$setVideoProcessor$0((VideoFrame) this.f$1);
                break;
            default:
                DataCollection.removePositionWatcher$lambda$0((DataCollection) this.f$0, (PositionWatcher) this.f$1);
                break;
        }
    }
}
