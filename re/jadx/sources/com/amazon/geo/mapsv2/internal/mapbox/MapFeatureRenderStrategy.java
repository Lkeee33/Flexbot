package com.amazon.geo.mapsv2.internal.mapbox;

import com.amazon.rabbit.platform.tasks.aspects.AspectExecutorInteractor;
import java.util.List;
import kotlin.Metadata;
import org.maplibre.android.maps.Style;
import org.maplibre.geojson.Feature;

/* JADX INFO: compiled from: MapFeatureRenderStrategy.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H&J\u001f\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\fH&¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/geo/mapsv2/internal/mapbox/MapFeatureRenderStrategy;", "", "visibleLayersIds", "", "", "getVisibleLayersIds", "()Ljava/util/List;", "setFeatures", "", AspectExecutorInteractor.RUNTIME_RESOURCE, "Lorg/maplibre/android/maps/Style;", "features", "Lorg/maplibre/geojson/Feature;", "expansionZoomForCluster", "", "clusterFeature", "(Lorg/maplibre/android/maps/Style;Lorg/maplibre/geojson/Feature;)Ljava/lang/Double;", "clearAll", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MapFeatureRenderStrategy {
    void clearAll(Style style);

    Double expansionZoomForCluster(Style style, Feature clusterFeature);

    List<String> getVisibleLayersIds();

    void setFeatures(Style style, List<Feature> features);
}
