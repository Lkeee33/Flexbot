package com.amazon.rabbit.platform.io;

import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GZipEventEmitter.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/platform/io/GZipEventEmitter;", "Lcom/amazon/rabbit/platform/io/GZipMetricsProvider;", "eventClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "<init>", "(Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;)V", "reportDecompressedSize", "", "decompressedSizeBytes", "", "topic", "", "reportDecompressionRejected", "Companion", "MessageBus-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GZipEventEmitter implements GZipMetricsProvider {
    public static final String ACTIVITY_TYPE_GZIP_DECOMPRESS = "gzip_decompress";
    private final IRabbitEventClient eventClient;

    @Inject
    public GZipEventEmitter(IRabbitEventClient eventClient) {
        Intrinsics.checkNotNullParameter(eventClient, "eventClient");
        this.eventClient = eventClient;
    }

    @Override // com.amazon.rabbit.platform.io.GZipMetricsProvider
    public void reportDecompressedSize(int decompressedSizeBytes, String topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        IRabbitEvent iRabbitEventCreate = this.eventClient.create(EventNames.MESSAGEBROKER_DEQUEUED_MESSAGE);
        iRabbitEventCreate.addAttribute(EventAttributes.ACTIVITY_TYPE, ACTIVITY_TYPE_GZIP_DECOMPRESS);
        iRabbitEventCreate.addAttribute(EventAttributes.TOPIC, topic);
        iRabbitEventCreate.addMetric(EventMetrics.FILE_SIZE_BYTES, Integer.valueOf(decompressedSizeBytes));
        iRabbitEventCreate.addSuccessMetric();
        this.eventClient.record(iRabbitEventCreate);
    }

    @Override // com.amazon.rabbit.platform.io.GZipMetricsProvider
    public void reportDecompressionRejected(String topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        IRabbitEvent iRabbitEventCreate = this.eventClient.create(EventNames.MESSAGEBROKER_DEQUEUED_MESSAGE);
        iRabbitEventCreate.addAttribute(EventAttributes.ACTIVITY_TYPE, ACTIVITY_TYPE_GZIP_DECOMPRESS);
        iRabbitEventCreate.addAttribute(EventAttributes.TOPIC, topic);
        iRabbitEventCreate.addAttribute(EventAttributes.FAILURE_REASON, "decompressed_size_exceeds_max_bytes");
        iRabbitEventCreate.addFailureMetric();
        this.eventClient.record(iRabbitEventCreate);
    }
}
