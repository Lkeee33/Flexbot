package com.amazon.rabbit.speedtracker.data;

import androidx.collection.LruCache;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultTrackDataProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0007H\u0016J\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u0006H\u0016J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\tH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/speedtracker/data/DefaultTrackDataProvider;", "Lcom/amazon/rabbit/speedtracker/data/TrackDataProvider;", "<init>", "()V", "sharedMetrics", "Landroidx/collection/LruCache;", "Lcom/amazon/rabbitmobilemetrics/keys/EventMetrics;", "", "sharedAttributes", "Lcom/amazon/rabbitmobilemetrics/keys/EventAttributes;", "", "addMetric", "", "metric", "value", "addAttribute", "attribute", "getMetric", "getAttributes", "Companion", "RabbitSpeedTracker-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DefaultTrackDataProvider implements TrackDataProvider {
    private static final int CACHE_SIZE = 10;
    private final LruCache<EventMetrics, Number> sharedMetrics = new LruCache<>(10);
    private final LruCache<EventAttributes, String> sharedAttributes = new LruCache<>(10);

    @Override // com.amazon.rabbit.speedtracker.data.TrackDataProvider
    public void addAttribute(EventAttributes attribute, String value) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        Intrinsics.checkNotNullParameter(value, "value");
        this.sharedAttributes.put(attribute, value);
    }

    @Override // com.amazon.rabbit.speedtracker.data.TrackDataProvider
    public void addMetric(EventMetrics metric, Number value) {
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(value, "value");
        this.sharedMetrics.put(metric, value);
    }

    @Override // com.amazon.rabbit.speedtracker.data.TrackDataProvider
    public String getAttributes(EventAttributes attribute) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        return this.sharedAttributes.get(attribute);
    }

    @Override // com.amazon.rabbit.speedtracker.data.TrackDataProvider
    public Number getMetric(EventMetrics metric) {
        Intrinsics.checkNotNullParameter(metric, "metric");
        return this.sharedMetrics.get(metric);
    }
}
