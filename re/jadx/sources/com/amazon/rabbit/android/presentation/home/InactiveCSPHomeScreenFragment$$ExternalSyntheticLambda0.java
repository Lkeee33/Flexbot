package com.amazon.rabbit.android.presentation.home;

import com.amazon.rabbit.doorstepservices.business.exchange.exit.ExitExchangeInteractor;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class InactiveCSPHomeScreenFragment$$ExternalSyntheticLambda0 implements Callable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ InactiveCSPHomeScreenFragment$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                return ((InactiveCSPHomeScreenFragment) obj).lambda$onStart$0();
            default:
                return ((ExitExchangeInteractor) obj).convertToExitStatus$RabbitAndroidDoorStepServices_release();
        }
    }
}
