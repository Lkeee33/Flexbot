package com.amazon.flex.scheduling.map.internal;

import com.amazon.flex.scheduling.map.models.SchedulingMapAnnotation;
import com.amazon.flex.scheduling.map.models.SchedulingMapCameraMode;
import com.amazon.flex.scheduling.map.models.SchedulingMapCoverage;
import com.amazon.flex.scheduling.map.models.SchedulingMapMode;
import com.amazon.flex.scheduling.map.models.SchedulingMapReachRing;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SchedulingMapController.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0003H&J&\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&J\b\u0010\u0014\u001a\u00020\tH&J\b\u0010\u0015\u001a\u00020\tH&J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0012\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH&J\u0010\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001eH&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/map/internal/SchedulingMapController;", "", "userLocationEnabled", "", "getUserLocationEnabled", "()Z", "setUserLocationEnabled", "(Z)V", "addSchedulingMarkers", "", "schedulingMapAnnotations", "", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapAnnotation;", "enableMarkerClickListeners", "addMapPolygon", "schedulingMapCoverage", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapCoverage;", "fitMap", "labelText", "", "clearPolygon", "clearMarkers", "setMapMode", "mapMode", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapMode;", "setReachRing", "reachRing", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapReachRing;", "setCameraMode", "cameraMode", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapCameraMode;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SchedulingMapController {

    /* JADX INFO: compiled from: SchedulingMapController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void addMapPolygon$default(SchedulingMapController schedulingMapController, SchedulingMapCoverage schedulingMapCoverage, boolean z2, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addMapPolygon");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        if ((i2 & 4) != 0) {
            str = null;
        }
        schedulingMapController.addMapPolygon(schedulingMapCoverage, z2, str);
    }

    static /* synthetic */ void addSchedulingMarkers$default(SchedulingMapController schedulingMapController, List list, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSchedulingMarkers");
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        schedulingMapController.addSchedulingMarkers(list, z2);
    }

    void addMapPolygon(SchedulingMapCoverage schedulingMapCoverage, boolean fitMap, String labelText);

    void addSchedulingMarkers(List<SchedulingMapAnnotation> schedulingMapAnnotations, boolean enableMarkerClickListeners);

    void clearMarkers();

    void clearPolygon();

    boolean getUserLocationEnabled();

    void setCameraMode(SchedulingMapCameraMode cameraMode);

    void setMapMode(SchedulingMapMode mapMode);

    void setReachRing(SchedulingMapReachRing reachRing);

    void setUserLocationEnabled(boolean z2);
}
