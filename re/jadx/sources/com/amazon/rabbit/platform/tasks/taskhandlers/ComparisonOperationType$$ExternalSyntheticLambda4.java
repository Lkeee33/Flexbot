package com.amazon.rabbit.platform.tasks.taskhandlers;

import com.withpersona.sdk2.jsonlogic.operations.logic.equals.strict.StrictEquals;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class ComparisonOperationType$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ComparisonOperationType$$ExternalSyntheticLambda4(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return ComparisonOperationType._init_$lambda$5((Predicate) obj, ((Boolean) obj2).booleanValue());
            default:
                return Boolean.valueOf(StrictEquals.evaluateLogic$lambda$0(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
        }
    }
}
