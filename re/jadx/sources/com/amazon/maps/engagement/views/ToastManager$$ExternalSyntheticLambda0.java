package com.amazon.maps.engagement.views;

import androidx.camera.camera2.interop.Camera2CameraControl;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.amazon.weblab.mobile.util.DelayedExecutorService;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class ToastManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ToastManager$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ToastManager) this.f$0).removeToast((String) this.f$1);
                break;
            case 1:
                ((Camera2CameraControl) this.f$0).lambda$addCaptureRequestOptions$2((CallbackToFutureAdapter.Completer) this.f$1);
                break;
            default:
                ((DelayedExecutorService) this.f$0).lambda$submit$1((Runnable) this.f$1);
                break;
        }
    }
}
