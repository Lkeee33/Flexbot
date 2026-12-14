package com.amazon.rabbit.speedtracker.data;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrackDataProviderFactory.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/speedtracker/data/TrackDataProviderFactory;", "", "<init>", "()V", "dataProviderMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/amazon/rabbit/speedtracker/data/TrackFeature;", "Lcom/amazon/rabbit/speedtracker/data/TrackDataProvider;", "putTrackDataProvider", "", "trackFeature", "trackDataProvider", "getTrackDataProvider", "RabbitSpeedTracker-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TrackDataProviderFactory {
    public static final TrackDataProviderFactory INSTANCE = new TrackDataProviderFactory();
    private static final ConcurrentHashMap<TrackFeature, TrackDataProvider> dataProviderMap = new ConcurrentHashMap<>();

    private TrackDataProviderFactory() {
    }

    public final TrackDataProvider getTrackDataProvider(TrackFeature trackFeature) {
        TrackDataProvider trackDataProviderPutIfAbsent;
        Intrinsics.checkNotNullParameter(trackFeature, "trackFeature");
        ConcurrentHashMap<TrackFeature, TrackDataProvider> concurrentHashMap = dataProviderMap;
        TrackDataProvider defaultTrackDataProvider = concurrentHashMap.get(trackFeature);
        if (defaultTrackDataProvider == null && (trackDataProviderPutIfAbsent = concurrentHashMap.putIfAbsent(trackFeature, (defaultTrackDataProvider = new DefaultTrackDataProvider()))) != null) {
            defaultTrackDataProvider = trackDataProviderPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(defaultTrackDataProvider, "getOrPut(...)");
        return defaultTrackDataProvider;
    }

    public final void putTrackDataProvider(TrackFeature trackFeature, TrackDataProvider trackDataProvider) {
        Intrinsics.checkNotNullParameter(trackFeature, "trackFeature");
        Intrinsics.checkNotNullParameter(trackDataProvider, "trackDataProvider");
        dataProviderMap.put(trackFeature, trackDataProvider);
    }
}
