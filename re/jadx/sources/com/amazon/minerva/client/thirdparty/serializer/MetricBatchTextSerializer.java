package com.amazon.minerva.client.thirdparty.serializer;

import com.amazon.ion.IonException;
import com.amazon.minerva.client.thirdparty.metric.IonMetricEvent;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes26.dex */
public class MetricBatchTextSerializer implements MetricBatchSerializer {
    @Override // com.amazon.minerva.client.thirdparty.serializer.MetricBatchSerializer
    public List<IonMetricEvent> deserialize(byte[] bArr) throws IOException, IonException {
        return IonMetricEventConverter.convertIonBinaryToIonMetricEvents(bArr);
    }

    @Override // com.amazon.minerva.client.thirdparty.serializer.MetricBatchSerializer
    public byte[] serialize(List<IonMetricEvent> list) throws IOException, IonException {
        return IonMetricEventConverter.convertIonMetricEventsToIonText(list).getBytes();
    }
}
