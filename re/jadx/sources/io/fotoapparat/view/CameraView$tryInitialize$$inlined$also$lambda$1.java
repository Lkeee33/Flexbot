package io.fotoapparat.view;

import android.graphics.SurfaceTexture;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: CameraView.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class CameraView$tryInitialize$$inlined$also$lambda$1 extends Lambda implements Function1<SurfaceTexture, Unit> {
    public final /* synthetic */ CameraView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraView$tryInitialize$$inlined$also$lambda$1(CameraView cameraView) {
        super(1);
        this.this$0 = cameraView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(SurfaceTexture surfaceTexture) {
        SurfaceTexture receiver$0 = surfaceTexture;
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        CameraView cameraView = this.this$0;
        cameraView.surfaceTexture = receiver$0;
        cameraView.textureLatch.countDown();
        return Unit.INSTANCE;
    }
}
