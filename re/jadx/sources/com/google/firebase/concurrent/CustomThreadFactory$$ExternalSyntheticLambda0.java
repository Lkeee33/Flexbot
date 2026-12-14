package com.google.firebase.concurrent;

import android.os.Process;
import android.os.StrictMode;
import com.amazon.ags.APStateEnum;
import com.amazon.rabbit.android.securedelivery.securedeliverylockprogress.SecureDeliveryLockProgressView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class CustomThreadFactory$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ CustomThreadFactory$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                CustomThreadFactory customThreadFactory = (CustomThreadFactory) this.f$0;
                Runnable runnable = (Runnable) this.f$1;
                Process.setThreadPriority(customThreadFactory.priority);
                StrictMode.ThreadPolicy threadPolicy = customThreadFactory.policy;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                break;
            default:
                SecureDeliveryLockProgressView.AnonymousClass2.onAnimationEnd$lambda$1((SecureDeliveryLockProgressView) this.f$0, (APStateEnum) this.f$1);
                break;
        }
    }
}
