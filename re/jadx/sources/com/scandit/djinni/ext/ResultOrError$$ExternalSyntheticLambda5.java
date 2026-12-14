package com.scandit.djinni.ext;

import kotlin.ResultKt;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class ResultOrError$$ExternalSyntheticLambda5 implements ResultOrError.ErrorHandler {
    public static Ref$ObjectRef m(Object obj) {
        ResultKt.throwOnFailure(obj);
        return new Ref$ObjectRef();
    }

    @Override // com.scandit.djinni.ext.ResultOrError.ErrorHandler
    public Object apply(Object obj) {
        return ResultOrError.lambda$errorOrNull$7(obj);
    }
}
