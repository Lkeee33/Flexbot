package org.maplibre.android.maps;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import androidx.annotation.UiThread;
import java.util.ArrayList;
import java.util.Iterator;
import org.maplibre.android.annotations.BubbleLayout;
import org.maplibre.android.annotations.InfoWindow;
import org.maplibre.android.annotations.Marker;
import org.maplibre.android.annotations.Polygon;
import org.maplibre.android.annotations.PolygonOptions;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.camera.CameraUpdate;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.geometry.LatLngBounds;
import org.maplibre.android.gestures.MoveGestureDetector;
import org.maplibre.android.gestures.RotateGestureDetector;
import org.maplibre.android.gestures.StandardScaleGestureDetector;
import org.maplibre.android.location.LocationComponent;

/* JADX INFO: loaded from: classes21.dex */
@UiThread
public final class MapLibreMap {
    private static final String TAG = "Mbgl-MapLibreMap";
    public AnnotationManager annotationManager;
    public final ArrayList awaitingStyleGetters = new ArrayList();
    public final CameraChangeDispatcher cameraChangeDispatcher;
    public boolean debugActive;
    public final ArrayList developerAnimationStartedListeners;
    public LocationComponent locationComponent;
    public final NativeMap nativeMapView;
    public final OnGesturesManagerInteractionListener onGesturesManagerInteractionListener;
    public final Projection projection;
    public boolean started;

    @Nullable
    public Style style;

    @Nullable
    public Style.OnStyleLoaded styleLoadedCallback;
    public final Transform transform;
    public final UiSettings uiSettings;

    public interface CancelableCallback {
        void onCancel();

        void onFinish();
    }

    public interface OnCameraIdleListener {
        void onCameraIdle();
    }

    public interface OnCameraMoveCanceledListener {
        void onCameraMoveCanceled();
    }

    public interface OnCameraMoveListener {
        void onCameraMove();
    }

    public interface OnCameraMoveStartedListener {
        public static final int REASON_API_ANIMATION = 3;
        public static final int REASON_API_GESTURE = 1;
        public static final int REASON_DEVELOPER_ANIMATION = 2;

        void onCameraMoveStarted(int i2);
    }

    public interface OnDeveloperAnimationListener {
        void onDeveloperAnimationStarted();
    }

    public interface OnFlingListener {
        void onFling();
    }

    public interface OnFpsChangedListener {
    }

    public interface OnGesturesManagerInteractionListener {
    }

    public interface OnMapClickListener {
        boolean onMapClick(@NonNull LatLng latLng);
    }

    public interface OnMapLongClickListener {
        boolean onMapLongClick(@NonNull LatLng latLng);
    }

    public interface OnMoveListener {
        void onMove(@NonNull MoveGestureDetector moveGestureDetector);

        void onMoveBegin(@NonNull MoveGestureDetector moveGestureDetector);

        void onMoveEnd(@NonNull MoveGestureDetector moveGestureDetector);
    }

    public interface OnRotateListener {
        void onRotate(@NonNull RotateGestureDetector rotateGestureDetector);

        void onRotateBegin(@NonNull RotateGestureDetector rotateGestureDetector);

        void onRotateEnd(@NonNull RotateGestureDetector rotateGestureDetector);
    }

    public interface OnScaleListener {
        void onScale(@NonNull StandardScaleGestureDetector standardScaleGestureDetector);

        void onScaleBegin(@NonNull StandardScaleGestureDetector standardScaleGestureDetector);

        void onScaleEnd(@NonNull StandardScaleGestureDetector standardScaleGestureDetector);
    }

    public interface OnShoveListener {
        void onShove();

        void onShoveBegin();

        void onShoveEnd();
    }

    public interface SnapshotReadyCallback {
        void onSnapshotReady(@NonNull Bitmap bitmap);
    }

    public MapLibreMap(NativeMap nativeMap, Transform transform, UiSettings uiSettings, Projection projection, OnGesturesManagerInteractionListener onGesturesManagerInteractionListener, CameraChangeDispatcher cameraChangeDispatcher, ArrayList arrayList) {
        this.nativeMapView = nativeMap;
        this.uiSettings = uiSettings;
        this.projection = projection;
        this.transform = transform;
        this.onGesturesManagerInteractionListener = onGesturesManagerInteractionListener;
        this.cameraChangeDispatcher = cameraChangeDispatcher;
        this.developerAnimationStartedListeners = arrayList;
    }

    @NonNull
    @Deprecated
    public final Polygon addPolygon(@NonNull PolygonOptions polygonOptions) {
        PolygonContainer polygonContainer = this.annotationManager.polygons;
        polygonContainer.getClass();
        Polygon polygon = polygonOptions.polygon;
        NativeMap nativeMap = polygonContainer.nativeMap;
        long jAddPolygon = nativeMap != null ? nativeMap.addPolygon(polygon) : 0L;
        polygon.id = jAddPolygon;
        polygon.maplibreMap = this;
        polygonContainer.annotations.put(jAddPolygon, polygon);
        return polygon;
    }

    public final void animateCamera(@NonNull CameraUpdate cameraUpdate, int i2, @Nullable CancelableCallback cancelableCallback) {
        if (i2 <= 0) {
            throw new IllegalArgumentException("Null duration passed into animateCamera");
        }
        notifyDeveloperAnimationListeners();
        this.transform.animateCamera(this, cameraUpdate, i2, cancelableCallback);
    }

    public final void easeCamera(@NonNull CameraUpdate cameraUpdate, int i2, boolean z2, @Nullable CancelableCallback cancelableCallback) {
        if (i2 <= 0) {
            throw new IllegalArgumentException("Null duration passed into easeCamera");
        }
        notifyDeveloperAnimationListeners();
        Transform transform = this.transform;
        transform.getClass();
        CameraPosition cameraPosition = cameraUpdate.getCameraPosition(this);
        if (cameraPosition == null || cameraPosition.equals(transform.cameraPosition)) {
            if (cancelableCallback != null) {
                cancelableCallback.onFinish();
            }
        } else {
            transform.cancelTransitions();
            transform.cameraChangeDispatcher.onCameraMoveStarted(3);
            if (cancelableCallback != null) {
                transform.cameraCancelableCallback = cancelableCallback;
            }
            transform.mapView.mapChangeReceiver.onCameraDidChangeListenerList.add(transform);
            transform.nativeMap.easeTo(cameraPosition.target, cameraPosition.zoom, cameraPosition.bearing, cameraPosition.tilt, cameraPosition.padding, i2, z2);
        }
    }

    @Nullable
    public final CameraPosition getCameraForLatLngBounds(@NonNull LatLngBounds latLngBounds, @NonNull @Size(4) int[] iArr) {
        Transform transform = this.transform;
        return this.nativeMapView.getCameraForLatLngBounds(latLngBounds, iArr, transform.nativeMap.getBearing(), transform.nativeMap.getPitch());
    }

    @Nullable
    public final Style getStyle() {
        Style style = this.style;
        if (style == null || !style.fullyLoaded) {
            return null;
        }
        return style;
    }

    public final void notifyDeveloperAnimationListeners() {
        Iterator it = this.developerAnimationStartedListeners.iterator();
        while (it.hasNext()) {
            ((OnDeveloperAnimationListener) it.next()).onDeveloperAnimationStarted();
        }
    }

    public final void onUpdateRegionChange() {
        ArrayList<InfoWindow> arrayList = this.annotationManager.infoWindowManager.infoWindows;
        if (arrayList.isEmpty()) {
            return;
        }
        for (InfoWindow infoWindow : arrayList) {
            MapLibreMap mapLibreMap = infoWindow.maplibreMap.get();
            Marker marker = infoWindow.boundMarker.get();
            View view = infoWindow.view.get();
            if (mapLibreMap != null && marker != null && view != null) {
                PointF pointFPixelForLatLng = mapLibreMap.projection.nativeMapView.pixelForLatLng(marker.getPosition());
                infoWindow.coordinates = pointFPixelForLatLng;
                if (view instanceof BubbleLayout) {
                    view.setX((pointFPixelForLatLng.x + infoWindow.viewWidthOffset) - infoWindow.markerWidthOffset);
                } else {
                    view.setX((pointFPixelForLatLng.x - (view.getMeasuredWidth() / 2)) - infoWindow.markerWidthOffset);
                }
                view.setY(infoWindow.coordinates.y + infoWindow.viewHeightOffset);
            }
        }
    }

    public final void setStyle(String str, Style.OnStyleLoaded onStyleLoaded) {
        Style.Builder builder = new Style.Builder();
        builder.styleUri = str;
        this.styleLoadedCallback = onStyleLoaded;
        this.locationComponent.onLocationLayerStop();
        Style style = this.style;
        if (style != null) {
            style.clear();
        }
        NativeMap nativeMap = this.nativeMapView;
        this.style = new Style(builder, nativeMap);
        if (!TextUtils.isEmpty(builder.styleUri)) {
            nativeMap.setStyleUri(builder.styleUri);
        } else if (TextUtils.isEmpty(builder.styleJson)) {
            nativeMap.setStyleJson("{\"version\": 8,\"sources\": {},\"layers\": []}");
        } else {
            nativeMap.setStyleJson(builder.styleJson);
        }
    }
}
