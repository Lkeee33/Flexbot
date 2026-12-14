package com.amazon.rabbit.android.react;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitEventClient;
import com.amazon.rabbit.android.metrics.AnalyticsEvent;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class NativeRouteAssignmentModuleModule$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ NativeRouteAssignmentModuleModule$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                NativeRouteAssignmentModuleModule.setToolbarTitle$lambda$0((NativeRouteAssignmentModuleModule) this.f$0, (String) this.f$1);
                break;
            default:
                RabbitEventClient.recordEventAsync$lambda$0((RabbitEventClient) this.f$0, (AnalyticsEvent) this.f$1);
                break;
        }
    }
}
