package com.amazon.rabbit.platform.demo.activity;

import android.view.View;
import android.widget.EditText;
import com.swmansion.rnscreens.gamma.stack.header.StackHeaderCoordinator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes16.dex */
public final /* synthetic */ class PairingCodeActivity$$ExternalSyntheticLambda5 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ PairingCodeActivity$$ExternalSyntheticLambda5(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i2) {
            case 0:
                return PairingCodeActivity.validateManualInput$lambda$0((Ref$BooleanRef) obj3, ((Integer) obj).intValue(), (EditText) obj2);
            default:
                return StackHeaderCoordinator.setContentBehavior$lambda$0((StackHeaderCoordinator) obj3, ((Integer) obj).intValue(), (View) obj2);
        }
    }
}
