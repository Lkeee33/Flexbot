package androidx.compose.material.ripple;

import android.view.View;
import com.swmansion.gesturehandler.core.LongPressGestureHandler;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RippleHostView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RippleHostView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                RippleHostView.setRippleState$lambda$1((RippleHostView) obj);
                break;
            case 1:
                ((View) obj).requestLayout();
                break;
            default:
                ((LongPressGestureHandler) obj).activate(false);
                break;
        }
    }
}
