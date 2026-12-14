package com.amazon.kirchhoff.nodes;

import kotlin.Metadata;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: DataProducer.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/kirchhoff/nodes/DataProducer;", "Lcom/amazon/kirchhoff/nodes/DataNode;", "sampleData", "", "getSampleData", "()Ljava/lang/Object;", "outputDataFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "getOutputDataFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DataProducer extends DataNode {
    SharedFlow<?> getOutputDataFlow();

    Object getSampleData();
}
