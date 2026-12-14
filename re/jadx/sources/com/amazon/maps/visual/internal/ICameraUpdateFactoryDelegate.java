package com.amazon.maps.visual.internal;

import android.graphics.Point;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.location.model.geofence.LatLngBounds;
import com.amazon.maps.visual.model.MapPadding;
import com.amazon.maps.visual.model.ViewportState;
import com.facebook.react.uimanager.ViewProps;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: ICameraUpdateFactoryDelegate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H'J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0006H&J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0010H&J \u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0010H&J \u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fH&J(\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fH'J(\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0010H&J(\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0018H&J \u0010\u0019\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012H&J(\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H&J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0018H&J\u0018\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH&J\b\u0010\u001f\u001a\u00020\bH&J\b\u0010 \u001a\u00020\bH&J\u0010\u0010!\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0018H&¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/internal/ICameraUpdateFactoryDelegate;", "", "createLatLngBounds", "Lcom/amazon/location/model/geofence/LatLngBounds;", "latLng", "", "Lcom/amazon/location/model/geofence/LatLng;", "newCameraPosition", "Lcom/amazon/maps/visual/internal/IViewportUpdateDelegate;", "state", "Lcom/amazon/maps/visual/model/ViewportState;", "newLatLng", "newLatLngBounds", "bounds", ViewProps.PADDING, "", "Lcom/amazon/maps/visual/model/MapPadding;", "bearing", "", "width", "height", "tilt", "newLatLngZoom", "zoom", "", "newLatLngZoomBearing", "newLatLngZoomBearingTilt", "zoomBy", "amount", "focus", "Landroid/graphics/Point;", "zoomIn", "zoomOut", "zoomTo", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICameraUpdateFactoryDelegate {
    @Deprecated
    LatLngBounds createLatLngBounds(LatLng latLng);

    @Deprecated
    LatLngBounds createLatLngBounds(List<LatLng> latLng);

    IViewportUpdateDelegate newCameraPosition(ViewportState state);

    IViewportUpdateDelegate newLatLng(LatLng latLng);

    IViewportUpdateDelegate newLatLngBounds(LatLngBounds bounds, double bearing, double tilt, int padding);

    IViewportUpdateDelegate newLatLngBounds(LatLngBounds bounds, double bearing, double tilt, MapPadding padding);

    IViewportUpdateDelegate newLatLngBounds(LatLngBounds bounds, double bearing, int padding);

    IViewportUpdateDelegate newLatLngBounds(LatLngBounds bounds, double bearing, MapPadding padding);

    IViewportUpdateDelegate newLatLngBounds(LatLngBounds bounds, int padding);

    @Deprecated
    IViewportUpdateDelegate newLatLngBounds(LatLngBounds bounds, int width, int height, int padding);

    IViewportUpdateDelegate newLatLngBounds(LatLngBounds bounds, MapPadding padding);

    IViewportUpdateDelegate newLatLngZoom(LatLng latLng, float zoom);

    IViewportUpdateDelegate newLatLngZoomBearing(LatLng latLng, double zoom, double bearing);

    IViewportUpdateDelegate newLatLngZoomBearingTilt(LatLng latLng, double zoom, double bearing, double tilt);

    IViewportUpdateDelegate zoomBy(float amount);

    IViewportUpdateDelegate zoomBy(float amount, Point focus);

    IViewportUpdateDelegate zoomIn();

    IViewportUpdateDelegate zoomOut();

    IViewportUpdateDelegate zoomTo(float zoom);
}
