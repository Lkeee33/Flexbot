package androidx.camera.video.internal.encoder;

import com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EncoderImpl$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ long f$1;

    public /* synthetic */ EncoderImpl$$ExternalSyntheticLambda1(int i2, long j2, Object obj) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((EncoderImpl) this.f$0).lambda$pause$5(this.f$1);
                break;
            default:
                RNGestureHandlerButtonViewManager.ButtonViewGroup.animatePressOut$lambda$1((RNGestureHandlerButtonViewManager.ButtonViewGroup) this.f$0, this.f$1);
                break;
        }
    }
}
