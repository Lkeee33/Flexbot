package com.amazon.geo.mapsv2.metrics;

import kotlin.Metadata;
import org.maplibre.android.maps.MapLibreMap;

/* JADX INFO: compiled from: IMapLibreEventObserverManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/geo/mapsv2/metrics/IMapLibreEventObserverManager;", "", "registerObserver", "", "map", "Lorg/maplibre/android/maps/MapLibreMap;", "unregisterObserver", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IMapLibreEventObserverManager {
    void registerObserver(MapLibreMap map);

    void unregisterObserver(MapLibreMap map);
}
