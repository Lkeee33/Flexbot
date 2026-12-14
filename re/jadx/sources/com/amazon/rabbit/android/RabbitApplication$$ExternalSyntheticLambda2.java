package com.amazon.rabbit.android;

import com.amazon.rabbit.android.business.schedulingoffers.preferences.SetProviderPreferencesRunnable;
import com.swmansion.rnscreens.gamma.stack.host.StackContainer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class RabbitApplication$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RabbitApplication$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((RabbitApplication) obj).lambda$onCreate$0();
                break;
            case 1:
                ((SetProviderPreferencesRunnable) obj).lambda$handleGatewayException$0();
                break;
            default:
                ((StackContainer) obj).updateTopFragment();
                break;
        }
    }
}
