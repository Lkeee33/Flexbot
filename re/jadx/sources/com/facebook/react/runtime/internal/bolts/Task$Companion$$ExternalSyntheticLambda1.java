package com.facebook.react.runtime.internal.bolts;

import com.amazon.driversafety.rabbit.enforcement.RabbitSafetyEnforcementConfigManager;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class Task$Companion$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ Task$Companion$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Task.Companion.call$lambda$2((Callable) this.f$0, (TaskCompletionSource) this.f$1);
                break;
            default:
                ((RabbitSafetyEnforcementConfigManager) this.f$0).cacheConfiguration((String) this.f$1);
                break;
        }
    }
}
