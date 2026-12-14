package com.facebook.react.modules.debug;

import com.scandit.datacapture.barcode.internal.module.count.ui.status.j;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class FpsDebugFrameCallback$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ FpsDebugFrameCallback$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                FpsDebugFrameCallback.start$lambda$0((FpsDebugFrameCallback) obj);
                break;
            default:
                j.a((Function0) obj);
                break;
        }
    }
}
