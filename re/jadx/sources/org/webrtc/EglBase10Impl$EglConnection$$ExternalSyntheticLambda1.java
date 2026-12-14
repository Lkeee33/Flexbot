package org.webrtc;

import androidx.room.MultiInstanceInvalidationClient;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class EglBase10Impl$EglConnection$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ EglBase10Impl$EglConnection$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((EglBase10Impl.EglConnection) obj).lambda$new$0();
                break;
            default:
                MultiInstanceInvalidationClient.setUpRunnable$lambda$1((MultiInstanceInvalidationClient) obj);
                break;
        }
    }
}
