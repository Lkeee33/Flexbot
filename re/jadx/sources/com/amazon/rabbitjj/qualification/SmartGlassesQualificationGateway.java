package com.amazon.rabbitjj.qualification;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SmartGlassesQualificationGateway.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/qualification/SmartGlassesQualificationGateway;", "", "fetchQualification", "Lcom/amazon/rabbitjj/qualification/QualificationFetchResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SmartGlassesQualificationGateway {
    Object fetchQualification(Continuation<? super QualificationFetchResult> continuation);
}
