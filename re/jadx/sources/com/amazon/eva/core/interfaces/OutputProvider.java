package com.amazon.eva.core.interfaces;

import kotlin.Metadata;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: OutputProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/eva/core/interfaces/OutputProvider;", "", "processedOutputFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/amazon/eva/core/interfaces/EVAEvent;", "getProcessedOutputFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OutputProvider {
    SharedFlow<EVAEvent<?>> getProcessedOutputFlow();
}
