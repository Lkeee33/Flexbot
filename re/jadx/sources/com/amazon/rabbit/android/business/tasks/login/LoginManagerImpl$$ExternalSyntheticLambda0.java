package com.amazon.rabbit.android.business.tasks.login;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.scandit.datacapture.barcode.internal.module.spark.ui.toast.z;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes28.dex */
public final /* synthetic */ class LoginManagerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ LoginManagerImpl$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((WeblabManager) obj).emitWeblabTreatmentMetrics();
                break;
            default:
                z.a((Function0) obj);
                break;
        }
    }
}
