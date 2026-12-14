package org.webrtc;

import com.facebook.react.bridge.CatalystInstanceImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class SurfaceTextureHelper$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SurfaceTextureHelper$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((SurfaceTextureHelper) obj).lambda$dispose$6();
                break;
            case 1:
                ((androidx.camera.video.internal.audio.AudioSource) obj).lambda$start$1();
                break;
            case 2:
                ((Function0) obj).invoke();
                break;
            default:
                ((CatalystInstanceImpl) obj).lambda$destroy$1();
                break;
        }
    }
}
