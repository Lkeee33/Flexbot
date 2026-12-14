package org.webrtc;

import androidx.camera.core.Preview;
import androidx.camera.core.impl.CameraInternal;
import androidx.room.QueryInterceptorDatabase;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class EglRenderer$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ EglRenderer$$ExternalSyntheticLambda4(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((EglRenderer) this.f$0).lambda$release$0((CountDownLatch) this.f$1);
                break;
            case 1:
                ((Preview) this.f$0).lambda$createPipeline$0((CameraInternal) this.f$1);
                break;
            default:
                QueryInterceptorDatabase.execSQL$lambda$10((QueryInterceptorDatabase) this.f$0, (String) this.f$1);
                break;
        }
    }
}
