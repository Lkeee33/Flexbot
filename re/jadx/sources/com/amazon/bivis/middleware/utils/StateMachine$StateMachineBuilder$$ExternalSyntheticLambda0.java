package com.amazon.bivis.middleware.utils;

import androidx.compose.runtime.Composer;
import com.amazon.rabbit.smartpackage.ui.ComposableSingletons$ErrorContentKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class StateMachine$StateMachineBuilder$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ StateMachine$StateMachineBuilder$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return StateMachine.StateMachineBuilder.errorHandler$lambda$0((StateMachine) obj, (Throwable) obj2);
            default:
                return ComposableSingletons$ErrorContentKt.lambda__734707020$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    }
}
