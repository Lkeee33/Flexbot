package androidx.media3.common;

import androidx.camera.video.internal.audio.AudioSource;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.amazon.rabbit.android.presentation.arrivalscan.RouteScanActivity;
import com.google.common.util.concurrent.ListenableFuture;
import com.scandit.datacapture.core.capture.DataCaptureContext;
import com.scandit.datacapture.core.capture.DataCaptureMode;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class SimpleBasePlayer$$ExternalSyntheticLambda39 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ SimpleBasePlayer$$ExternalSyntheticLambda39(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((SimpleBasePlayer) this.f$0).lambda$updateStateForPendingOperation$64((ListenableFuture) this.f$1);
                break;
            case 1:
                ((AudioSource) this.f$0).lambda$release$4((CallbackToFutureAdapter.Completer) this.f$1);
                break;
            case 2:
                super/*com.squareup.otto.Bus*/.post(this.f$1);
                break;
            case 3:
                RouteScanActivity.bypassRouteScanningForUiTestsIfNeeded$lambda$1((RouteScanActivity) this.f$0, (String) this.f$1);
                break;
            default:
                DataCaptureContext.b((DataCaptureContext) this.f$0, (DataCaptureMode) this.f$1);
                break;
        }
    }
}
