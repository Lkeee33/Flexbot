package com.withpersona.sdk2.jsonlogic.operations.numeric.compare;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class GreaterThan$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(GreaterThan.evaluateLogic$lambda$0(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
    }
}
