package androidx.camera.core;

import com.facebook.react.ReactInstanceManager;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SurfaceRequest$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ SurfaceRequest$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((SurfaceRequest.TransformationInfoListener) this.f$0).onTransformationInfoUpdate((SurfaceRequest.TransformationInfo) this.f$1);
                break;
            default:
                ((ReactInstanceManager) this.f$0).lambda$runCreateReactContextOnNewThread$1((ReactApplicationContext) this.f$1);
                break;
        }
    }
}
