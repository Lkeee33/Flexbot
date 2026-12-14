package androidx.camera.video.internal.encoder;

import android.content.Context;
import com.amazon.rabbit.android.performance.PerformanceOverlay;
import com.facebook.react.views.scroll.MaintainVisibleScrollPositionHelper;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EncoderImpl$$ExternalSyntheticLambda8 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ EncoderImpl$$ExternalSyntheticLambda8(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((EncoderImpl) obj).signalEndOfInputStream();
                break;
            case 1:
                PerformanceOverlay.captureSnapshot$lambda$0((Context) obj);
                break;
            default:
                ((MaintainVisibleScrollPositionHelper) obj).computeTargetView();
                break;
        }
    }
}
