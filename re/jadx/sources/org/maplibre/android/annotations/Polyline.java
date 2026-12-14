package org.maplibre.android.annotations;

import androidx.annotation.Keep;
import androidx.collection.LongSparseArray;
import org.maplibre.android.log.Logger;
import org.maplibre.android.maps.AnnotationManager;
import org.maplibre.android.maps.MapLibreMap;
import org.maplibre.android.maps.PolylineContainer;

/* JADX INFO: loaded from: classes21.dex */
@Deprecated
public final class Polyline extends BasePointCollection {

    @Keep
    private int color = -16777216;

    @Keep
    private float width = 10.0f;

    public final int getColor() {
        return this.color;
    }

    public final float getWidth() {
        return this.width;
    }

    public final void setColor(int i2) {
        this.color = i2;
        update();
    }

    public final void setWidth(float f2) {
        this.width = f2;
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
            PolylineContainer polylineContainer = annotationManager.polylines;
            polylineContainer.nativeMap.updatePolyline(this);
            LongSparseArray<Annotation> longSparseArray = polylineContainer.annotations;
            longSparseArray.setValueAt(longSparseArray.indexOfKey(this.id), this);
        }
    }
}
