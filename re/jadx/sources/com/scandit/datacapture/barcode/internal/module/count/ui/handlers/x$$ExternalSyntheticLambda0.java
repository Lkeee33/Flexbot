package com.scandit.datacapture.barcode.internal.module.count.ui.handlers;

import com.amazon.rabbit.android.presentation.biometrics.liveness.LivenessCheckView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class x$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ x$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                x.a((x) this.f$0, (ArrayList) this.f$1);
                break;
            default:
                LivenessCheckView.showSuccessProgressCompleted$lambda$0((LivenessCheckView) this.f$0, (Function0) this.f$1);
                break;
        }
    }
}
