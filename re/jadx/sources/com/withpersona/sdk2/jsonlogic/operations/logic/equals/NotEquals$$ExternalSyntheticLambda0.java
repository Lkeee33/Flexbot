package com.withpersona.sdk2.jsonlogic.operations.logic.equals;

import com.amazon.rabbit.platform.tasks.taskhandlers.ComparisonOperationType;
import com.amazon.rabbit.platform.tasks.taskhandlers.Predicate;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class NotEquals$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NotEquals$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(NotEquals.evaluateLogic$lambda$0(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
            default:
                return ComparisonOperationType._init_$lambda$3((Predicate) obj, ((Boolean) obj2).booleanValue());
        }
    }
}
