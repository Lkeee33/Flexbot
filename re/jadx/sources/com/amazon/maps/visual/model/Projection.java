package com.amazon.maps.visual.model;

import android.graphics.Point;
import com.amazon.location.model.geofence.LatLng;
import kotlin.Metadata;

/* JADX INFO: compiled from: Projection.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/model/Projection;", "", "visibleRegion", "Lcom/amazon/maps/visual/model/VisibleRegion;", "getVisibleRegion", "()Lcom/amazon/maps/visual/model/VisibleRegion;", "fromScreenLocation", "Lcom/amazon/location/model/geofence/LatLng;", "point", "Landroid/graphics/Point;", "toScreenLocation", "location", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Projection {
    LatLng fromScreenLocation(Point point);

    VisibleRegion getVisibleRegion();

    Point toScreenLocation(LatLng location);
}
