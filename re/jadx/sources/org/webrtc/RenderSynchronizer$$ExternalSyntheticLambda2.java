package org.webrtc;

import androidx.core.widget.ContentLoadingProgressBar;
import androidx.room.RoomTrackingLiveData;
import com.amazon.rabbit.activityhub.presentation.view.CustomSeekBar;
import com.amazon.rabbit.android.react.FragmentHostLayout;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class RenderSynchronizer$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RenderSynchronizer$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((RenderSynchronizer) obj).lambda$new$0();
                break;
            case 1:
                ((androidx.camera.video.internal.audio.AudioSource) obj).lambda$stop$3();
                break;
            case 2:
                ((ContentLoadingProgressBar) obj).hideOnUiThread();
                break;
            case 3:
                RoomTrackingLiveData.invalidationRunnable$lambda$1((RoomTrackingLiveData) obj);
                break;
            case 4:
                ((CustomSeekBar) obj).updateProgressDimension();
                break;
            case 5:
                FragmentHostLayout.requestLayout$lambda$0((FragmentHostLayout) obj);
                break;
            default:
                ((Future) obj).cancel(false);
                break;
        }
    }
}
