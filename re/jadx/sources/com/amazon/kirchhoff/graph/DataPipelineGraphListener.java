package com.amazon.kirchhoff.graph;

import kotlin.Metadata;

/* JADX INFO: compiled from: DataPipelineGraphListener.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/kirchhoff/graph/DataPipelineGraphListener;", "", "graphAddedProducer", "", "identifier", "", "graphRemovedProducer", "graphSubscribedConsumerToProducer", "producerIdentifier", "consumerIdentifier", "graphUnsubscribedConsumerFromProducer", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DataPipelineGraphListener {
    void graphAddedProducer(String identifier);

    void graphRemovedProducer(String identifier);

    void graphSubscribedConsumerToProducer(String producerIdentifier, String consumerIdentifier);

    void graphUnsubscribedConsumerFromProducer(String producerIdentifier, String consumerIdentifier);
}
