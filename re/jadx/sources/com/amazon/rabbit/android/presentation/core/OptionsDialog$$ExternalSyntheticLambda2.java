package com.amazon.rabbit.android.presentation.core;

import android.app.Activity;
import com.amazon.rabbit.android.performance.PerformanceOverlay;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class OptionsDialog$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ boolean f$1;

    public /* synthetic */ OptionsDialog$$ExternalSyntheticLambda2(int i2, boolean z2, Object obj) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((OptionsDialog) this.f$0).lambda$updateSWAShipperOptOutChatStatus$5(this.f$1);
                break;
            default:
                PerformanceOverlay.AnonymousClass1.onActivityResumed$lambda$0$0((Activity) this.f$0, this.f$1);
                break;
        }
    }
}
