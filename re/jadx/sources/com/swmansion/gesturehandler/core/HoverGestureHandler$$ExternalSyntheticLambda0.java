package com.swmansion.gesturehandler.core;

import com.amazon.rabbit.android.presentation.core.DspDrawerManager;
import com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator.O;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class HoverGestureHandler$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ HoverGestureHandler$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((HoverGestureHandler) obj).finish();
                break;
            case 1:
                ((DspDrawerManager) obj).lambda$postFailClosedDrawerState$2();
                break;
            default:
                O.a((Map) obj);
                break;
        }
    }
}
