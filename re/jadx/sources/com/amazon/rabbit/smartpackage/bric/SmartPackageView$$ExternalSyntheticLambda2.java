package com.amazon.rabbit.smartpackage.bric;

import androidx.compose.runtime.Composer;
import com.amazon.rabbit.platform.workflow.RabbitToolbarHostKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class SmartPackageView$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SmartPackageView$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i2) {
            case 0:
                return SmartPackageView.composeView$lambda$0$0$0((SmartPackageView) obj3, (Composer) obj, ((Integer) obj2).intValue());
            default:
                return RabbitToolbarHostKt.RabbitToolbarHost$lambda$0$0$2$0$1((Function2) obj3, (Composer) obj, ((Integer) obj2).intValue());
        }
    }
}
