package com.amazon.rabbit.android.react;

import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.processing.concurrent.DualSurfaceProcessor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class NativeToolbarModuleModule$$ExternalSyntheticLambda18 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ NativeToolbarModuleModule$$ExternalSyntheticLambda18(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                NativeToolbarModuleModule.setRightButton$lambda$0((NativeToolbarModuleModule) this.f$0, (String) this.f$1);
                break;
            default:
                ((DualSurfaceProcessor) this.f$0).lambda$onOutputSurface$3((SurfaceOutput) this.f$1);
                break;
        }
    }
}
