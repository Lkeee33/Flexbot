package com.amazon.flex.scheduling.map.internal;

import com.amazon.location.model.geofence.LatLng;
import com.amazon.location.model.geofence.LatLngBounds;
import com.amazon.maps.visual.BitmapDescriptor;
import com.amazon.maps.visual.ViewportUpdate;
import kotlin.Metadata;

/* JADX INFO: compiled from: SchedulingMapFactoryWrapper.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000bH&J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/map/internal/SchedulingMapFactoryWrapper;", "", "getBitmapDescriptorForResource", "Lcom/amazon/maps/visual/BitmapDescriptor;", "drawableId", "", "getViewportUpdateForLatLong", "Lcom/amazon/maps/visual/ViewportUpdate;", "bounds", "Lcom/amazon/location/model/geofence/LatLng;", "getViewportUpdateForLatLongBounds", "Lcom/amazon/location/model/geofence/LatLngBounds;", "getViewportUpdateForLatLongZoom", "latLng", "zoom", "", "getBitmapDescriptorForLabel", "text", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SchedulingMapFactoryWrapper {
    BitmapDescriptor getBitmapDescriptorForLabel(String text);

    BitmapDescriptor getBitmapDescriptorForResource(int drawableId);

    ViewportUpdate getViewportUpdateForLatLong(LatLng bounds);

    ViewportUpdate getViewportUpdateForLatLongBounds(LatLngBounds bounds);

    ViewportUpdate getViewportUpdateForLatLongZoom(LatLng latLng, double zoom);
}
