package org.maplibre.android.maps;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import org.maplibre.android.annotations.Marker;
import org.maplibre.android.annotations.Polygon;
import org.maplibre.android.annotations.Polyline;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.geometry.LatLngBounds;
import org.maplibre.android.style.layers.Layer;
import org.maplibre.android.style.sources.Source;

/* JADX INFO: loaded from: classes21.dex */
public interface NativeMap {
    void addAnnotationIcon(String str, int i2, int i3, float f2, byte[] bArr);

    void addImages(Image[] imageArr);

    void addLayer(@NonNull Layer layer);

    void addLayerAbove(@NonNull Layer layer, @NonNull String str);

    void addLayerAt();

    void addLayerBelow(@NonNull Layer layer, @NonNull String str);

    long addMarker(Marker marker);

    long addPolygon(Polygon polygon);

    long addPolyline(Polyline polyline);

    void addSnapshotCallback(@NonNull MapLibreMap.SnapshotReadyCallback snapshotReadyCallback);

    void addSource(@NonNull Source source);

    void cancelTransitions();

    void destroy();

    void easeTo(@NonNull LatLng latLng, double d2, double d3, double d4, double[] dArr, long j2, boolean z2);

    void flyTo(@NonNull LatLng latLng, double d2, double d3, double d4, double[] dArr, long j2);

    double getBearing();

    CameraPosition getCameraForLatLngBounds(@NonNull LatLngBounds latLngBounds, int[] iArr, double d2, double d3);

    @NonNull
    CameraPosition getCameraPosition();

    double[] getContentPadding();

    @NonNull
    RectF getDensityDependantRectangle(RectF rectF);

    Bitmap getImage(String str);

    Layer getLayer(String str);

    @NonNull
    List<Layer> getLayers();

    double getMaxZoom();

    double getMetersPerPixelAtLatitude(double d2);

    double getMinZoom();

    double getPitch();

    Source getSource(@NonNull String str);

    @NonNull
    List<Source> getSources();

    @NonNull
    String getStyleUri();

    double getZoom();

    boolean isDestroyed();

    void jumpTo(@NonNull LatLng latLng, double d2, double d3, double d4, double[] dArr);

    LatLng latLngForPixel(@NonNull PointF pointF);

    void moveBy(double d2, double d3, long j2);

    @NonNull
    PointF pixelForLatLng(@NonNull LatLng latLng);

    @NonNull
    long[] queryPointAnnotations(RectF rectF);

    @NonNull
    List queryRenderedFeatures(@NonNull PointF pointF, @Nullable String[] strArr);

    @NonNull
    List queryRenderedFeatures(@NonNull RectF rectF, @Nullable String[] strArr);

    @NonNull
    long[] queryShapeAnnotations(RectF rectF);

    void removeAnnotation(long j2);

    void removeAnnotations(long[] jArr);

    void removeImage(String str);

    boolean removeLayer(@NonNull String str);

    boolean removeLayer(@NonNull Layer layer);

    boolean removeSource();

    boolean removeSource(@NonNull Source source);

    void setApiBaseUrl(String str);

    void setBearing(double d2, double d3, double d4, long j2);

    void setContentPadding(double[] dArr);

    void setDebug(boolean z2);

    void setGestureInProgress(boolean z2);

    void setMaxPitch(double d2);

    void setMaxZoom(double d2);

    void setMinPitch(double d2);

    void setMinZoom(double d2);

    void setPitch(double d2);

    void setPrefetchZoomDelta(@IntRange(from = 0) int i2);

    void setStyleJson(String str);

    void setStyleUri(String str);

    void setTileCacheEnabled();

    void setZoom(double d2, @NonNull PointF pointF);

    void updatePolygon(@NonNull Polygon polygon);

    void updatePolyline(@NonNull Polyline polyline);
}
