package org.webrtc;

import androidx.room.QueryInterceptorStatement;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class JavaI420Buffer$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ JavaI420Buffer$$ExternalSyntheticLambda1(Object obj, int i2) {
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
            default:
                QueryInterceptorStatement.simpleQueryForString$lambda$4((QueryInterceptorStatement) obj);
                break;
        }
    }
}
