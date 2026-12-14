package com.swmansion.rnscreens.gamma.tabs.container;

import androidx.camera.core.processing.concurrent.DualSurfaceProcessorNode;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class TabsContainer$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ TabsContainer$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((TabsContainer) obj).requestLayout();
                break;
            default:
                ((DualSurfaceProcessorNode) obj).lambda$release$1();
                break;
        }
    }
}
