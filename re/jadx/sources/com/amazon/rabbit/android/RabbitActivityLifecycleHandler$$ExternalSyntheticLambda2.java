package com.amazon.rabbit.android;

import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.processing.concurrent.DualSurfaceProcessor;
import com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerActivity;
import com.amplifyframework.ui.liveness.camera.PreviewTextureView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class RabbitActivityLifecycleHandler$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ RabbitActivityLifecycleHandler$$ExternalSyntheticLambda2(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                RabbitActivityLifecycleHandler.recheckDeviceSecurityAfterRefresh$lambda$0((RabbitActivityLifecycleHandler) this.f$0, (Activity) this.f$1);
                break;
            case 1:
                ((DualSurfaceProcessor) this.f$0).lambda$onInputSurface$1((SurfaceRequest) this.f$1);
                break;
            case 2:
                ((GuidedNonAmazonLockerActivity) this.f$0).handleDataLoadError((Exception) this.f$1);
                break;
            default:
                PreviewTextureView.AnonymousClass1.onSurfaceTextureDestroyed$lambda$2((Surface) this.f$0, (SurfaceTexture) this.f$1);
                break;
        }
    }
}
