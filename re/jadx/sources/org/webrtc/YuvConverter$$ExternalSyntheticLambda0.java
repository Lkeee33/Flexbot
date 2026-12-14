package org.webrtc;

import androidx.camera.core.imagecapture.TakePictureManager;
import java.nio.ByteBuffer;
import y.a$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class YuvConverter$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ YuvConverter$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                JniCommon.nativeFreeByteBuffer((ByteBuffer) obj);
                break;
            case 1:
                ((TakePictureManager) obj).issueNextRequest();
                break;
            case 2:
                ((a$$ExternalSyntheticLambda0) obj).invoke();
                break;
            default:
                ((a$$ExternalSyntheticLambda0) obj).invoke();
                break;
        }
    }
}
