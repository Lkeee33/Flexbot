package androidx.camera.core.processing;

import androidx.camera.core.SurfaceRequest;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DefaultSurfaceProcessor$$ExternalSyntheticLambda11 implements Runnable {
    public final /* synthetic */ SurfaceRequest f$0;

    public /* synthetic */ DefaultSurfaceProcessor$$ExternalSyntheticLambda11(SurfaceRequest surfaceRequest) {
        this.f$0 = surfaceRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.willNotProvideSurface();
    }
}
