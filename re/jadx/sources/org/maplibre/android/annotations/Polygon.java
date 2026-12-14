package org.maplibre.android.annotations;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.collection.LongSparseArray;
import java.util.ArrayList;
import java.util.List;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.log.Logger;
import org.maplibre.android.maps.AnnotationManager;
import org.maplibre.android.maps.MapLibreMap;
import org.maplibre.android.maps.PolygonContainer;

/* JADX INFO: loaded from: classes21.dex */
@Deprecated
public final class Polygon extends BasePointCollection {

    @Keep
    private int fillColor = -16777216;

    @Keep
    private int strokeColor = -16777216;

    @Keep
    private List<List<LatLng>> holes = new ArrayList();

    public final void addHole(List<LatLng> list) {
        this.holes.add(list);
        update();
    }

    public final int getFillColor() {
        return this.fillColor;
    }

    @NonNull
    public final ArrayList getHoles() {
        return new ArrayList(this.holes);
    }

    public final int getStrokeColor() {
        return this.strokeColor;
    }

    public final void setFillColor(int i2) {
        this.fillColor = i2;
        update();
    }

    public final void setHoles(@NonNull ArrayList arrayList) {
        this.holes = new ArrayList(arrayList);
        update();
    }

    public final void setStrokeColor(int i2) {
        this.strokeColor = i2;
        update();
    }

    @Override // org.maplibre.android.annotations.BasePointCollection
    public final void update() {
        MapLibreMap mapLibreMap = this.maplibreMap;
        if (mapLibreMap != null) {
            AnnotationManager annotationManager = mapLibreMap.annotationManager;
            annotationManager.getClass();
            long j2 = this.id;
            if (j2 == -1 || annotationManager.annotationsArray.indexOfKey(j2) <= -1) {
                Logger.w("Mbgl-AnnotationManager", String.format("Attempting to update non-added %s with value %s", getClass().getCanonicalName(), this));
                return;
            }
            PolygonContainer polygonContainer = annotationManager.polygons;
            polygonContainer.nativeMap.updatePolygon(this);
            LongSparseArray<Annotation> longSparseArray = polygonContainer.annotations;
            longSparseArray.setValueAt(longSparseArray.indexOfKey(this.id), this);
        }
    }
}
