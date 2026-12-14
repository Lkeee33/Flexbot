package com.amazon.rabbit.android.react;

import com.amazon.rabbit.android.business.schedulingoffers.GetPooledServiceAreasForProviderRunnable;
import com.amazon.rabbit.android.business.schedulingoffers.SchedulingOfferResponseCode;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class NativeToolbarModuleModule$$ExternalSyntheticLambda16 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ NativeToolbarModuleModule$$ExternalSyntheticLambda16(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                NativeToolbarModuleModule.setHelpOptions$lambda$0((NativeToolbarModuleModule) this.f$0, (String) this.f$1);
                break;
            default:
                ((GetPooledServiceAreasForProviderRunnable) this.f$0).lambda$handleGatewayException$2((SchedulingOfferResponseCode) this.f$1);
                break;
        }
    }
}
