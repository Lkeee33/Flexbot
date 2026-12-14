package org.maplibre.android.annotations;

import android.content.res.Resources;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import org.maplibre.android.R$dimen;
import org.maplibre.android.R$id;
import org.maplibre.android.R$layout;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.maps.MapLibreMap;
import org.maplibre.android.maps.MapView;

/* JADX INFO: loaded from: classes21.dex */
@Deprecated
public class Marker extends Annotation {

    @Nullable
    @Keep
    private String iconId;

    @Nullable
    public InfoWindow infoWindow;
    public boolean infoWindowShown;

    @Keep
    private LatLng position;

    public final LatLng getPosition() {
        return this.position;
    }

    public final void hideInfoWindow() {
        InfoWindow infoWindow = this.infoWindow;
        if (infoWindow != null) {
            infoWindow.close();
        }
        this.infoWindowShown = false;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0173  */
    @Nullable
    public final InfoWindow showInfoWindow(@NonNull MapLibreMap mapLibreMap, @NonNull MapView mapView) {
        boolean z2;
        float f2;
        boolean z3;
        boolean z4;
        this.maplibreMap = mapLibreMap;
        mapLibreMap.annotationManager.infoWindowManager.getClass();
        if (this.infoWindow == null && mapView.getContext() != null) {
            int i2 = R$layout.maplibre_infowindow_content;
            MapLibreMap mapLibreMap2 = this.maplibreMap;
            InfoWindow infoWindow = new InfoWindow();
            infoWindow.layoutRes = i2;
            infoWindow.initialize(LayoutInflater.from(mapView.getContext()).inflate(i2, (ViewGroup) mapView, false), mapLibreMap2);
            this.infoWindow = infoWindow;
        }
        InfoWindow infoWindow2 = this.infoWindow;
        if (mapView.getContext() != null) {
            View viewInflate = infoWindow2.view.get();
            if (viewInflate == null) {
                viewInflate = LayoutInflater.from(mapView.getContext()).inflate(infoWindow2.layoutRes, (ViewGroup) mapView, false);
                infoWindow2.initialize(viewInflate, mapLibreMap);
            }
            infoWindow2.maplibreMap = new WeakReference<>(mapLibreMap);
            TextView textView = (TextView) viewInflate.findViewById(R$id.infowindow_title);
            if (TextUtils.isEmpty(null)) {
                textView.setVisibility(8);
            } else {
                textView.setText((CharSequence) null);
                textView.setVisibility(0);
            }
            TextView textView2 = (TextView) viewInflate.findViewById(R$id.infowindow_description);
            if (TextUtils.isEmpty(null)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText((CharSequence) null);
                textView2.setVisibility(0);
            }
        }
        LatLng latLng = this.position;
        infoWindow2.getClass();
        infoWindow2.boundMarker = new WeakReference<>(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        MapLibreMap mapLibreMap3 = infoWindow2.maplibreMap.get();
        View view = infoWindow2.view.get();
        if (view == null || mapLibreMap3 == null) {
            z2 = true;
        } else {
            view.measure(0, 0);
            float f3 = 0;
            infoWindow2.markerWidthOffset = f3;
            PointF pointFPixelForLatLng = mapLibreMap3.projection.nativeMapView.pixelForLatLng(latLng);
            infoWindow2.coordinates = pointFPixelForLatLng;
            float measuredWidth = (pointFPixelForLatLng.x - (view.getMeasuredWidth() / 2)) + f3;
            float measuredHeight = (infoWindow2.coordinates.y - view.getMeasuredHeight()) + f3;
            if (view instanceof BubbleLayout) {
                Resources resources = mapView.getContext().getResources();
                float measuredWidth2 = view.getMeasuredWidth() + measuredWidth;
                float right = mapView.getRight();
                float left = mapView.getLeft();
                float dimension = resources.getDimension(R$dimen.maplibre_infowindow_margin);
                float dimension2 = resources.getDimension(R$dimen.maplibre_infowindow_tipview_width) / 2.0f;
                float measuredWidth3 = (view.getMeasuredWidth() / 2) - dimension2;
                float f4 = infoWindow2.coordinates.x;
                if (f4 >= 0.0f && f4 <= mapView.getWidth()) {
                    float f5 = infoWindow2.coordinates.y;
                    if (f5 >= 0.0f && f5 <= mapView.getHeight()) {
                        if (measuredWidth2 > right) {
                            float f6 = measuredWidth2 - right;
                            f2 = measuredWidth - f6;
                            measuredWidth3 += f6 + dimension2;
                            measuredWidth2 = f2 + view.getMeasuredWidth();
                            z3 = true;
                        } else {
                            f2 = measuredWidth;
                            z3 = false;
                        }
                        if (measuredWidth < left) {
                            float f7 = left - measuredWidth;
                            f2 += f7;
                            measuredWidth3 -= f7 + dimension2;
                            measuredWidth = f2;
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z3) {
                            float f8 = right - measuredWidth2;
                            if (f8 < dimension) {
                                float f9 = dimension - f8;
                                f2 -= f9;
                                measuredWidth3 = (f9 - dimension2) + measuredWidth3;
                                measuredWidth = f2;
                            }
                        }
                        if (z4) {
                            float f10 = measuredWidth - left;
                            if (f10 < dimension) {
                                float f11 = dimension - f10;
                                measuredWidth = f2 + f11;
                                measuredWidth3 -= f11 - dimension2;
                            } else {
                                measuredWidth = f2;
                            }
                        } else {
                            measuredWidth = f2;
                        }
                    }
                }
                BubbleLayout bubbleLayout = (BubbleLayout) view;
                float f12 = bubbleLayout.arrowWidth;
                float f13 = bubbleLayout.arrowHeight;
                int paddingLeft = bubbleLayout.getPaddingLeft();
                int paddingRight = bubbleLayout.getPaddingRight();
                int paddingTop = bubbleLayout.getPaddingTop();
                int paddingBottom = bubbleLayout.getPaddingBottom();
                float f14 = measuredWidth;
                int i3 = bubbleLayout.arrowDirection.value;
                if (i3 == 0) {
                    paddingLeft = (int) (paddingLeft - f12);
                } else if (i3 == 1) {
                    paddingRight = (int) (paddingRight - f12);
                } else if (i3 == 2) {
                    paddingTop = (int) (paddingTop - f13);
                } else if (i3 == 3) {
                    paddingBottom = (int) (paddingBottom - f13);
                }
                float f15 = bubbleLayout.strokeWidth;
                if (f15 > 0.0f) {
                    paddingLeft = (int) (paddingLeft - f15);
                    paddingRight = (int) (paddingRight - f15);
                    paddingTop = (int) (paddingTop - f15);
                    paddingBottom = (int) (paddingBottom - f15);
                }
                bubbleLayout.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                bubbleLayout.arrowPosition = measuredWidth3;
                bubbleLayout.initPadding();
                measuredWidth = f14;
            }
            view.setX(measuredWidth);
            view.setY(measuredHeight);
            infoWindow2.viewWidthOffset = (measuredWidth - infoWindow2.coordinates.x) - f3;
            infoWindow2.viewHeightOffset = -view.getMeasuredHeight();
            infoWindow2.close();
            mapView.addView(view, layoutParams);
            z2 = true;
            infoWindow2.isVisible = true;
        }
        this.infoWindowShown = z2;
        return infoWindow2;
    }

    public final String toString() {
        return "Marker [position[" + this.position + "]]";
    }
}
