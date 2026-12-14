package androidx.camera.core.processing;

import android.media.MediaPlayer;
import androidx.camera.core.impl.DeferrableSurface;
import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewCarouselVideoLayout;
import com.amazon.rabbit.android.presentation.navigation.NavigationActivity;
import com.amazon.rabbit.android.presentation.stops.StopArrivalFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SurfaceEdge$SettableSurface$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SurfaceEdge$SettableSurface$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((DeferrableSurface) obj).decrementUseCount();
                break;
            case 1:
                ViewCarouselVideoLayout.releaseMediaPlayer$lambda$0((MediaPlayer) obj);
                break;
            case 2:
                ((NavigationActivity) obj).setupPoiFragmentDeferred();
                break;
            default:
                ((StopArrivalFragment) obj).lambda$resetStorageForScanContextOnStopIdChanged$0();
                break;
        }
    }
}
