package com.facebook.react.bridge;

import com.amazon.rabbit.android.presentation.scan.ScanditFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CatalystInstanceImpl$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ CatalystInstanceImpl$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((CatalystInstanceImpl) obj).lambda$destroy$0();
                break;
            default:
                ((ScanditFragment) obj).lambda$onCreate$2();
                break;
        }
    }
}
