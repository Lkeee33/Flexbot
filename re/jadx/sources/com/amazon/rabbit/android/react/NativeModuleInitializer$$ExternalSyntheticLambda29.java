package com.amazon.rabbit.android.react;

import android.app.Activity;
import com.amazon.rabbit.android.amxl.onroad.amazonbusinessservices.replenishments.replenishmentschecklist.ReplenishmentsChecklistRouter;
import com.amazon.rabbit.brics.dependency.DependencyContext;
import com.amazon.rabbit.brics.dependency.Parameters;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class NativeModuleInitializer$$ExternalSyntheticLambda29 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NativeModuleInitializer$$ExternalSyntheticLambda29(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i2) {
            case 0:
                return NativeModuleInitializer.registerHomescreenModules$lambda$1$0$0((Function1) obj3, (Activity) obj, (String) obj2);
            default:
                return ReplenishmentsChecklistRouter.lambda$0$0((ReplenishmentsChecklistRouter) obj3, (DependencyContext) obj, (Parameters) obj2);
        }
    }
}
