package com.amazon.eva.core.interfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FeatureRegistry.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/eva/core/interfaces/FeatureRegistry;", "", "registerFeature", "", "feature", "Lcom/amazon/eva/core/interfaces/EVAFeature;", "(Lcom/amazon/eva/core/interfaces/EVAFeature;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FeatureRegistry {
    Object registerFeature(EVAFeature eVAFeature, Continuation<? super Unit> continuation);
}
