package com.swmansion.rnscreens;

import android.app.Activity;
import com.google.firebase.concurrent.DelegatingScheduledExecutorService;
import com.google.firebase.concurrent.DelegatingScheduledFuture;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class ScreenWindowTraits$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ScreenWindowTraits$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ScreenWindowTraits.setStyle$lambda$0((Activity) this.f$0, (String) this.f$1);
                break;
            default:
                DelegatingScheduledExecutorService.lambda$schedule$0((Runnable) this.f$0, (DelegatingScheduledFuture.AnonymousClass1) this.f$1);
                break;
        }
    }
}
