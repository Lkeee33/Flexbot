package com.amazon.kirchhoff.nodes;

import kotlin.Metadata;

/* JADX INFO: compiled from: DataInput.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\fR\u0018\u0010\u0003\u001a\u00020\u0004X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/kirchhoff/nodes/DataInput;", "InputType", "Lcom/amazon/kirchhoff/nodes/DataProducer;", "ingestionState", "Lcom/amazon/kirchhoff/nodes/ConsumerState;", "getIngestionState", "()Lcom/amazon/kirchhoff/nodes/ConsumerState;", "setIngestionState", "(Lcom/amazon/kirchhoff/nodes/ConsumerState;)V", "ingestData", "", "data", "(Ljava/lang/Object;)V", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DataInput<InputType> extends DataProducer {
    ConsumerState getIngestionState();

    void ingestData(InputType data);

    void setIngestionState(ConsumerState consumerState);
}
