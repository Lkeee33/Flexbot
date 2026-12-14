package com.amazon.maps.visualnav.camera;

import kotlin.Metadata;

/* JADX INFO: compiled from: INavigationCameraCalculator.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\u001c\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visualnav/camera/INavigationCameraCalculator;", "", "updateSpeed", "", "speedMps", "", "getAverageSpeed", "getZoomAndTilt", "Lcom/amazon/maps/visualnav/camera/CameraZoomTilt;", "distanceToManeuverMeters", "shouldZoomManeuver", "", "clear", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface INavigationCameraCalculator {

    /* JADX INFO: compiled from: INavigationCameraCalculator.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ CameraZoomTilt getZoomAndTilt$default(INavigationCameraCalculator iNavigationCameraCalculator, double d2, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getZoomAndTilt");
        }
        if ((i2 & 1) != 0) {
            d2 = Double.MAX_VALUE;
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return iNavigationCameraCalculator.getZoomAndTilt(d2, z2);
    }

    void clear();

    double getAverageSpeed();

    CameraZoomTilt getZoomAndTilt(double distanceToManeuverMeters, boolean shouldZoomManeuver);

    void updateSpeed(double speedMps);
}
