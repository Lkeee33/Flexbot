package androidx.camera.core.processing;

import androidx.camera.core.impl.DeferrableSurface;
import androidx.compose.ui.platform.AbstractComposeView;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SurfaceEdge$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SurfaceEdge$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((DeferrableSurface) obj).close();
                break;
            case 1:
                ((AbstractComposeView) obj).attachedToWindow();
                break;
            default:
                ((SurfaceMountingManager) obj).lambda$stopSurface$0();
                break;
        }
    }
}
