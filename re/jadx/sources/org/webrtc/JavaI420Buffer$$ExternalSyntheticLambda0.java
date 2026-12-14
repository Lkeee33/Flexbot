package org.webrtc;

import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.room.QueryInterceptorStatement;
import com.amazon.rabbit.android.presentation.scan.PickupScanFragmentWithRecyclerView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class JavaI420Buffer$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ JavaI420Buffer$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((VideoFrame.I420Buffer) obj).release();
                break;
            case 1:
                ((Camera2CameraControlImpl) obj).updateSessionConfigSynchronous();
                break;
            case 2:
                QueryInterceptorStatement.executeInsert$lambda$2((QueryInterceptorStatement) obj);
                break;
            default:
                ((PickupScanFragmentWithRecyclerView.SyncItineraryCallBack) obj).onItinerarySynced();
                break;
        }
    }
}
