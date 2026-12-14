package org.maplibre.android.maps;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.collection.LongSparseArray;
import com.amazon.rabbit.android.shared.callAgent.InitiateCallToAgentRequestCallback;
import com.google.firebase.messaging.Constants;
import com.google.firebase.messaging.WithinAppServiceConnection;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import org.maplibre.android.MapLibre;
import org.maplibre.android.annotations.Annotation;
import org.maplibre.android.annotations.Icon;
import org.maplibre.android.annotations.Marker;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.camera.CameraUpdate;
import org.maplibre.android.camera.CameraUpdateFactory;
import org.maplibre.android.constants.MapLibreConstants;
import org.maplibre.android.location.LocationComponent;
import org.maplibre.android.log.Logger;
import org.maplibre.android.maps.widgets.CompassView;
import org.maplibre.android.utils.BitmapUtils;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class MapView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MapView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                final MapView mapView = (MapView) obj;
                int i3 = MapView.$r8$clinit;
                mapView.post(new Runnable() { // from class: org.maplibre.android.maps.MapView.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        final MapView mapView2 = MapView.this;
                        if (mapView2.destroyed || mapView2.maplibreMap != null) {
                            return;
                        }
                        Context context = mapView2.getContext();
                        FocalPointInvalidator focalPointInvalidator = mapView2.focalInvalidator;
                        focalPointInvalidator.focalPointChangeListeners.add(new FocalPointChangeListener() { // from class: org.maplibre.android.maps.MapView.1
                            @Override // org.maplibre.android.maps.FocalPointChangeListener
                            public final void onFocalPointChanged(PointF pointF) {
                                MapView.this.focalPoint = pointF;
                            }
                        });
                        Projection projection = new Projection(mapView2.nativeMapView, mapView2);
                        float f2 = mapView2.maplibreMapOptions.pixelRatio;
                        if (f2 == 0.0f) {
                            f2 = mapView2.getResources().getDisplayMetrics().density;
                        }
                        UiSettings uiSettings = new UiSettings(projection, focalPointInvalidator, f2, mapView2);
                        LongSparseArray longSparseArray = new LongSparseArray();
                        IconManager iconManager = new IconManager(mapView2.nativeMapView);
                        NativeMap nativeMap = mapView2.nativeMapView;
                        AnnotationManager annotationManager = new AnnotationManager(mapView2, longSparseArray, iconManager, new AnnotationContainer(nativeMap, longSparseArray), new MarkerContainer(nativeMap, longSparseArray, iconManager), new PolygonContainer(nativeMap, longSparseArray), new PolylineContainer(nativeMap, longSparseArray), new ShapeAnnotationContainer(nativeMap, longSparseArray));
                        Transform transform = new Transform(mapView2, mapView2.nativeMapView, mapView2.cameraDispatcher);
                        ArrayList arrayList = new ArrayList();
                        MapLibreMap mapLibreMap = new MapLibreMap(mapView2.nativeMapView, transform, uiSettings, projection, mapView2.registerTouchListener, mapView2.cameraDispatcher, arrayList);
                        mapView2.maplibreMap = mapLibreMap;
                        annotationManager.maplibreMap = mapLibreMap;
                        mapLibreMap.annotationManager = annotationManager;
                        MapGestureDetector mapGestureDetector = new MapGestureDetector(context, transform, projection, uiSettings, annotationManager, mapView2.cameraDispatcher);
                        mapView2.mapGestureDetector = mapGestureDetector;
                        mapView2.mapKeyListener = new MapKeyListener(transform, uiSettings, mapGestureDetector);
                        MapLibreMap mapLibreMap2 = mapView2.maplibreMap;
                        mapLibreMap2.locationComponent = new LocationComponent(mapLibreMap2, transform, arrayList);
                        mapView2.setClickable(true);
                        mapView2.setLongClickable(true);
                        mapView2.setFocusable(true);
                        mapView2.setFocusableInTouchMode(true);
                        mapView2.requestDisallowInterceptTouchEvent(true);
                        ((NativeMapView) mapView2.nativeMapView).setReachability(MapLibre.isConnected().booleanValue());
                        Bundle bundle = mapView2.savedInstanceState;
                        if (bundle == null) {
                            MapLibreMap mapLibreMap3 = mapView2.maplibreMap;
                            MapLibreMapOptions mapLibreMapOptions = mapView2.maplibreMapOptions;
                            NativeMap nativeMap2 = mapLibreMap3.nativeMapView;
                            NativeMap nativeMap3 = mapLibreMap3.nativeMapView;
                            Transform transform2 = mapLibreMap3.transform;
                            NativeMap nativeMap4 = transform2.nativeMap;
                            CameraPosition cameraPosition = mapLibreMapOptions.cameraPosition;
                            if (cameraPosition != null && !cameraPosition.equals(CameraPosition.DEFAULT)) {
                                transform2.moveCamera(mapLibreMap3, CameraUpdateFactory.newCameraPosition(cameraPosition), null);
                            }
                            transform2.setMinZoom(mapLibreMapOptions.minZoom);
                            transform2.setMaxZoom(mapLibreMapOptions.maxZoom);
                            double d2 = mapLibreMapOptions.minPitch;
                            if (d2 < 0.0d || d2 > 60.0d) {
                                Logger.e("Mbgl-Transform", "Not setting minPitchPreference, value is in unsupported range: " + d2);
                            } else {
                                nativeMap4.setMinPitch(d2);
                            }
                            double d3 = mapLibreMapOptions.maxPitch;
                            if (d3 < 0 || d3 > 60.0d) {
                                Logger.e("Mbgl-Transform", "Not setting maxPitchPreference, value is in unsupported range: " + d3);
                            } else {
                                nativeMap4.setMaxPitch(d3);
                            }
                            UiSettings uiSettings2 = mapLibreMap3.uiSettings;
                            uiSettings2.getClass();
                            Resources resources = context.getResources();
                            uiSettings2.zoomGesturesEnabled = mapLibreMapOptions.zoomGesturesEnabled;
                            uiSettings2.scrollGesturesEnabled = mapLibreMapOptions.scrollGesturesEnabled;
                            uiSettings2.horizontalScrollGesturesEnabled = mapLibreMapOptions.horizontalScrollGesturesEnabled;
                            uiSettings2.rotateGesturesEnabled = mapLibreMapOptions.rotateGesturesEnabled;
                            uiSettings2.tiltGesturesEnabled = mapLibreMapOptions.tiltGesturesEnabled;
                            uiSettings2.doubleTapGesturesEnabled = mapLibreMapOptions.doubleTapGesturesEnabled;
                            uiSettings2.quickZoomGesturesEnabled = mapLibreMapOptions.quickZoomGesturesEnabled;
                            if (mapLibreMapOptions.compassEnabled) {
                                uiSettings2.initialiseCompass(mapLibreMapOptions, resources);
                            }
                            if (mapLibreMapOptions.logoEnabled) {
                                uiSettings2.initialiseLogo(mapLibreMapOptions, resources);
                            }
                            if (mapLibreMapOptions.attributionEnabled) {
                                uiSettings2.initialiseAttribution(context, mapLibreMapOptions);
                            }
                            boolean z2 = mapLibreMapOptions.debugActive;
                            mapLibreMap3.debugActive = z2;
                            nativeMap2.setDebug(z2);
                            String str = mapLibreMapOptions.apiBaseUri;
                            if (!TextUtils.isEmpty(str)) {
                                nativeMap2.setApiBaseUrl(str);
                            }
                            if (mapLibreMapOptions.prefetchesTiles) {
                                nativeMap3.setPrefetchZoomDelta(mapLibreMapOptions.prefetchZoomDelta);
                            } else {
                                nativeMap3.setPrefetchZoomDelta(0);
                            }
                        } else {
                            MapLibreMap mapLibreMap4 = mapView2.maplibreMap;
                            mapLibreMap4.getClass();
                            CameraPosition cameraPosition2 = (CameraPosition) bundle.getParcelable(MapLibreConstants.STATE_CAMERA_POSITION);
                            UiSettings uiSettings3 = mapLibreMap4.uiSettings;
                            uiSettings3.getClass();
                            uiSettings3.horizontalScrollGesturesEnabled = bundle.getBoolean(MapLibreConstants.STATE_HORIZONAL_SCROLL_ENABLED);
                            uiSettings3.zoomGesturesEnabled = bundle.getBoolean(MapLibreConstants.STATE_ZOOM_ENABLED);
                            uiSettings3.scrollGesturesEnabled = bundle.getBoolean(MapLibreConstants.STATE_SCROLL_ENABLED);
                            uiSettings3.rotateGesturesEnabled = bundle.getBoolean(MapLibreConstants.STATE_ROTATE_ENABLED);
                            uiSettings3.tiltGesturesEnabled = bundle.getBoolean(MapLibreConstants.STATE_TILT_ENABLED);
                            uiSettings3.doubleTapGesturesEnabled = bundle.getBoolean(MapLibreConstants.STATE_DOUBLE_TAP_ENABLED);
                            uiSettings3.scaleVelocityAnimationEnabled = bundle.getBoolean(MapLibreConstants.STATE_SCALE_ANIMATION_ENABLED);
                            uiSettings3.rotateVelocityAnimationEnabled = bundle.getBoolean(MapLibreConstants.STATE_ROTATE_ANIMATION_ENABLED);
                            uiSettings3.flingVelocityAnimationEnabled = bundle.getBoolean(MapLibreConstants.STATE_FLING_ANIMATION_ENABLED);
                            uiSettings3.increaseRotateThresholdWhenScaling = bundle.getBoolean(MapLibreConstants.STATE_INCREASE_ROTATE_THRESHOLD);
                            uiSettings3.disableRotateWhenScaling = bundle.getBoolean(MapLibreConstants.STATE_DISABLE_ROTATE_WHEN_SCALING);
                            uiSettings3.increaseScaleThresholdWhenRotating = bundle.getBoolean(MapLibreConstants.STATE_INCREASE_SCALE_THRESHOLD);
                            uiSettings3.quickZoomGesturesEnabled = bundle.getBoolean(MapLibreConstants.STATE_QUICK_ZOOM_ENABLED);
                            uiSettings3.zoomRate = bundle.getFloat(MapLibreConstants.STATE_ZOOM_RATE, 1.0f);
                            MapView mapView3 = uiSettings3.mapView;
                            if (bundle.getBoolean(MapLibreConstants.STATE_COMPASS_ENABLED) && !uiSettings3.isCompassInitialized) {
                                uiSettings3.compassView = mapView3.initialiseCompassView();
                                uiSettings3.isCompassInitialized = true;
                            }
                            uiSettings3.setCompassEnabled(bundle.getBoolean(MapLibreConstants.STATE_COMPASS_ENABLED));
                            int i4 = bundle.getInt(MapLibreConstants.STATE_COMPASS_GRAVITY);
                            CompassView compassView = uiSettings3.compassView;
                            if (compassView != null) {
                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) compassView.getLayoutParams();
                                layoutParams.gravity = i4;
                                compassView.setLayoutParams(layoutParams);
                            }
                            uiSettings3.setCompassMargins(bundle.getInt(MapLibreConstants.STATE_COMPASS_MARGIN_LEFT), bundle.getInt(MapLibreConstants.STATE_COMPASS_MARGIN_TOP), bundle.getInt(MapLibreConstants.STATE_COMPASS_MARGIN_RIGHT), bundle.getInt(MapLibreConstants.STATE_COMPASS_MARGIN_BOTTOM));
                            boolean z3 = bundle.getBoolean(MapLibreConstants.STATE_COMPASS_FADE_WHEN_FACING_NORTH);
                            CompassView compassView2 = uiSettings3.compassView;
                            if (compassView2 != null) {
                                compassView2.fadeCompassViewFacingNorth = z3;
                            }
                            Drawable drawableFromByteArray = BitmapUtils.getDrawableFromByteArray(mapView3.getContext(), bundle.getByteArray(MapLibreConstants.STATE_COMPASS_IMAGE_BITMAP));
                            CompassView compassView3 = uiSettings3.compassView;
                            if (compassView3 != null) {
                                compassView3.setCompassImage(drawableFromByteArray);
                            }
                            if (bundle.getBoolean(MapLibreConstants.STATE_LOGO_ENABLED) && !uiSettings3.isLogoInitialized) {
                                uiSettings3.logoView = mapView3.initialiseLogoView();
                                uiSettings3.isLogoInitialized = true;
                            }
                            uiSettings3.setLogoEnabled(bundle.getBoolean(MapLibreConstants.STATE_LOGO_ENABLED));
                            int i5 = bundle.getInt(MapLibreConstants.STATE_LOGO_GRAVITY);
                            ImageView imageView = uiSettings3.logoView;
                            if (imageView != null) {
                                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
                                layoutParams2.gravity = i5;
                                imageView.setLayoutParams(layoutParams2);
                            }
                            uiSettings3.setLogoMargins(bundle.getInt(MapLibreConstants.STATE_LOGO_MARGIN_LEFT), bundle.getInt(MapLibreConstants.STATE_LOGO_MARGIN_TOP), bundle.getInt(MapLibreConstants.STATE_LOGO_MARGIN_RIGHT), bundle.getInt(MapLibreConstants.STATE_LOGO_MARGIN_BOTTOM));
                            if (bundle.getBoolean(MapLibreConstants.STATE_ATTRIBUTION_ENABLED) && !uiSettings3.isAttributionInitialized) {
                                uiSettings3.attributionsView = mapView3.initialiseAttributionView();
                                uiSettings3.isAttributionInitialized = true;
                            }
                            uiSettings3.setAttributionEnabled(bundle.getBoolean(MapLibreConstants.STATE_ATTRIBUTION_ENABLED));
                            int i6 = bundle.getInt(MapLibreConstants.STATE_ATTRIBUTION_GRAVITY);
                            ImageView imageView2 = uiSettings3.attributionsView;
                            if (imageView2 != null) {
                                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) imageView2.getLayoutParams();
                                layoutParams3.gravity = i6;
                                imageView2.setLayoutParams(layoutParams3);
                            }
                            int i7 = bundle.getInt(MapLibreConstants.STATE_ATTRIBUTION_MARGIN_LEFT);
                            int i8 = bundle.getInt(MapLibreConstants.STATE_ATTRIBUTION_MARGIN_TOP);
                            int i9 = bundle.getInt(MapLibreConstants.STATE_ATTRIBUTION_MARGIN_RIGHT);
                            int i10 = bundle.getInt(MapLibreConstants.STATE_ATTRIBUTION_MARGIN_BOTTOM);
                            ImageView imageView3 = uiSettings3.attributionsView;
                            if (imageView3 != null) {
                                UiSettings.setWidgetMargins(imageView3, i7, i8, i9, i10, uiSettings3.attributionsMargins);
                            }
                            uiSettings3.deselectMarkersOnTap = bundle.getBoolean(MapLibreConstants.STATE_DESELECT_MARKER_ON_TAP);
                            PointF pointF = (PointF) bundle.getParcelable(MapLibreConstants.STATE_USER_FOCAL_POINT);
                            if (pointF != null) {
                                uiSettings3.userProvidedFocalPoint = pointF;
                                uiSettings3.focalPointChangeListener.onFocalPointChanged(pointF);
                            }
                            if (cameraPosition2 != null) {
                                CameraUpdate cameraUpdateNewCameraPosition = CameraUpdateFactory.newCameraPosition(new CameraPosition.Builder(cameraPosition2).build());
                                mapLibreMap4.notifyDeveloperAnimationListeners();
                                mapLibreMap4.transform.moveCamera(mapLibreMap4, cameraUpdateNewCameraPosition, null);
                            }
                            mapLibreMap4.nativeMapView.setDebug(bundle.getBoolean(MapLibreConstants.STATE_DEBUG_ACTIVE));
                        }
                        MapCallback mapCallback = mapView2.mapCallback;
                        MapView mapView4 = MapView.this;
                        MapLibreMap mapLibreMap5 = mapView4.maplibreMap;
                        mapLibreMap5.transform.invalidateCameraPosition();
                        MarkerContainer markerContainer = mapLibreMap5.annotationManager.markers;
                        NativeMap nativeMap5 = markerContainer.nativeMapView;
                        LongSparseArray<Annotation> longSparseArray2 = markerContainer.annotations;
                        IconManager iconManager2 = markerContainer.iconManager;
                        for (Icon icon : iconManager2.iconMap.keySet()) {
                            Bitmap bitmap = icon.getBitmap();
                            NativeMap nativeMap6 = iconManager2.nativeMap;
                            String str2 = icon.mId;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            Bitmap bitmap2 = icon.mBitmap;
                            if (bitmap2 == null) {
                                throw new IllegalStateException("Required to set a Icon before calling getScale");
                            }
                            float density = bitmap2.getDensity();
                            if (density == 0.0f) {
                                density = 160.0f;
                            }
                            float f3 = density / 160.0f;
                            Bitmap bitmap3 = icon.mBitmap;
                            if (bitmap3 == null) {
                                throw new IllegalStateException("Required to set a Icon before calling toBytes");
                            }
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(icon.mBitmap.getHeight() * bitmap3.getRowBytes());
                            icon.mBitmap.copyPixelsToBuffer(byteBufferAllocate);
                            nativeMap6.addAnnotationIcon(str2, width, height, f3, byteBufferAllocate.array());
                        }
                        int size = longSparseArray2.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            Annotation annotation = longSparseArray2.get(i11);
                            if (annotation instanceof Marker) {
                                Marker marker = (Marker) annotation;
                                nativeMap5.removeAnnotation(annotation.id);
                                marker.id = nativeMap5.addMarker(marker);
                            }
                        }
                        AnnotationManager annotationManager2 = mapLibreMap5.annotationManager;
                        LongSparseArray<Annotation> longSparseArray3 = annotationManager2.annotationsArray;
                        int size2 = longSparseArray3.size();
                        for (int i12 = 0; i12 < size2; i12++) {
                            if (longSparseArray3.get(i12) instanceof Marker) {
                                NativeMap nativeMap7 = annotationManager2.iconManager.nativeMap;
                                throw null;
                            }
                        }
                        for (Marker marker2 : annotationManager2.selectedMarkers) {
                            if (marker2.infoWindowShown) {
                                marker2.hideInfoWindow();
                                marker2.showInfoWindow(mapLibreMap5, annotationManager2.mapView);
                            }
                        }
                        ArrayList arrayList2 = mapCallback.onMapReadyCallbackList;
                        if (arrayList2.size() > 0) {
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                OnMapReadyCallback onMapReadyCallback = (OnMapReadyCallback) it.next();
                                if (onMapReadyCallback != null) {
                                    onMapReadyCallback.onMapReady(mapView4.maplibreMap);
                                }
                                it.remove();
                            }
                        }
                        mapView4.maplibreMap.transform.invalidateCameraPosition();
                        MapLibreMap mapLibreMap6 = mapView2.maplibreMap;
                        mapLibreMap6.started = true;
                        LocationComponent locationComponent = mapLibreMap6.locationComponent;
                        locationComponent.isComponentStarted = true;
                        locationComponent.onLocationLayerStart();
                    }
                });
                break;
            case 1:
                ((InitiateCallToAgentRequestCallback) obj).onNetworkFailure();
                break;
            default:
                WithinAppServiceConnection.BindRequest bindRequest = (WithinAppServiceConnection.BindRequest) obj;
                Log.w(Constants.TAG, "Service took too long to process intent: " + bindRequest.intent.getAction() + " Releasing WakeLock.");
                bindRequest.taskCompletionSource.trySetResult(null);
                break;
        }
    }
}
