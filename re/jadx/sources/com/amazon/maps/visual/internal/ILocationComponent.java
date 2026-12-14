package com.amazon.maps.visual.internal;

import android.location.Location;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.maps.visual.events.MapCancelableCallback;
import com.amazon.maps.visual.model.UserLocationDrawableOptions;
import com.amazon.maps.visual.model.ViewportMode;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;

/* JADX INFO: compiled from: ILocationComponent.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0016H&J \u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H&J\u0010\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020-H&J\u0010\u0010.\u001a\u00020\"2\u0006\u0010,\u001a\u00020-H&J\u0018\u0010\u0006\u001a\u00020\"2\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u000201H&J\u0010\u00102\u001a\u00020\"2\u0006\u00103\u001a\u000204H&J\u0010\u00105\u001a\u00020\"2\u0006\u00106\u001a\u000207H&J\u0018\u00105\u001a\u00020\"2\u0006\u00106\u001a\u0002072\u0006\u0010'\u001a\u00020(H&J \u00105\u001a\u00020\"2\u0006\u00106\u001a\u0002072\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H&J\u0010\u00108\u001a\u00020\"2\u0006\u00109\u001a\u000207H&J\u0018\u00108\u001a\u00020\"2\u0006\u00109\u001a\u0002072\u0006\u0010'\u001a\u00020(H&J \u00108\u001a\u00020\"2\u0006\u00109\u001a\u0002072\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H&J\b\u0010:\u001a\u00020\"H&J\b\u0010;\u001a\u00020\"H&J\u0010\u0010<\u001a\u00020\"2\u0006\u0010=\u001a\u00020>H&J\b\u0010?\u001a\u00020>H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u00020\u001aX¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001f\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u000b\"\u0004\b \u0010\r¨\u0006@À\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/internal/ILocationComponent;", "", "cameraMode", "Lcom/amazon/maps/visual/internal/CameraMode;", "getCameraMode", "()Lcom/amazon/maps/visual/internal/CameraMode;", "setCameraMode", "(Lcom/amazon/maps/visual/internal/CameraMode;)V", "manualLocationUpdates", "", "getManualLocationUpdates", "()Z", "setManualLocationUpdates", "(Z)V", "renderMode", "Lcom/amazon/maps/visual/internal/RenderMode;", "getRenderMode", "()Lcom/amazon/maps/visual/internal/RenderMode;", "setRenderMode", "(Lcom/amazon/maps/visual/internal/RenderMode;)V", "isLocationComponentEnabled", DeviceInformationInspector.LAST_KNOWN_LOCATION, "Landroid/location/Location;", "getLastKnownLocation", "()Landroid/location/Location;", "userLocationDrawableOptions", "Lcom/amazon/maps/visual/model/UserLocationDrawableOptions;", "getUserLocationDrawableOptions", "()Lcom/amazon/maps/visual/model/UserLocationDrawableOptions;", "setUserLocationDrawableOptions", "(Lcom/amazon/maps/visual/model/UserLocationDrawableOptions;)V", "isDark", "setDark", "forceLocationUpdate", "", "location", "paddingWhileTracking", ViewProps.PADDING, "", MadsConstants.DURATION_MS, "", "cancelableCallback", "Lcom/amazon/maps/visual/events/MapCancelableCallback;", "addOnCameraTrackingChangedListener", "onCameraTrackingChangedListener", "Lcom/amazon/maps/visual/internal/OnCameraTrackingChangedListener;", "removeOnCameraTrackingChangedListener", "tracking", "locationCameraTransitionListener", "Lcom/amazon/maps/visual/internal/OnLocationCameraTransitionListener;", "setMaxAnimationFps", "maxAnimationFps", "", "tiltWhileTracking", "tilt", "", "zoomWhileTracking", "zoom", "cancelTiltWhileTrackingAnimation", "cancelZoomWhileTrackingAnimation", "setViewportMode", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/maps/visual/model/ViewportMode;", "getViewportMode", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ILocationComponent {
    void addOnCameraTrackingChangedListener(OnCameraTrackingChangedListener onCameraTrackingChangedListener);

    void cancelTiltWhileTrackingAnimation();

    void cancelZoomWhileTrackingAnimation();

    void forceLocationUpdate(Location location);

    CameraMode getCameraMode();

    Location getLastKnownLocation();

    boolean getManualLocationUpdates();

    RenderMode getRenderMode();

    UserLocationDrawableOptions getUserLocationDrawableOptions();

    ViewportMode getViewportMode();

    boolean isDark();

    boolean isLocationComponentEnabled();

    void paddingWhileTracking(double[] padding, long durationMs, MapCancelableCallback cancelableCallback);

    void removeOnCameraTrackingChangedListener(OnCameraTrackingChangedListener onCameraTrackingChangedListener);

    void setCameraMode(CameraMode cameraMode);

    void setCameraMode(CameraMode tracking, OnLocationCameraTransitionListener locationCameraTransitionListener);

    void setDark(boolean z2);

    void setManualLocationUpdates(boolean z2);

    void setMaxAnimationFps(int maxAnimationFps);

    void setRenderMode(RenderMode renderMode);

    void setUserLocationDrawableOptions(UserLocationDrawableOptions userLocationDrawableOptions);

    void setViewportMode(ViewportMode mode);

    void tiltWhileTracking(double tilt);

    void tiltWhileTracking(double tilt, long durationMs);

    void tiltWhileTracking(double tilt, long durationMs, MapCancelableCallback cancelableCallback);

    void zoomWhileTracking(double zoom);

    void zoomWhileTracking(double zoom, long durationMs);

    void zoomWhileTracking(double zoom, long durationMs, MapCancelableCallback cancelableCallback);
}
