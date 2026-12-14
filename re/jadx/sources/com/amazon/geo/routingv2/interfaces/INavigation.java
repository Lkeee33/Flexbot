package com.amazon.geo.routingv2.interfaces;

import com.amazon.geo.client.navigation.AnnouncementLevel;
import com.amazon.geo.client.navigation.AnnouncementListener;
import com.amazon.geo.client.navigation.BatchFetchRequest;
import com.amazon.geo.client.navigation.BatchRoutesCallback;
import com.amazon.geo.client.navigation.EnhancementListener;
import com.amazon.geo.client.navigation.GPSLocation;
import com.amazon.geo.client.navigation.GpsListener;
import com.amazon.geo.client.navigation.LaneGuidanceListener;
import com.amazon.geo.client.navigation.LocationListener;
import com.amazon.geo.client.navigation.ManeuverListener;
import com.amazon.geo.client.navigation.NavigationCancellationReason;
import com.amazon.geo.client.navigation.NavigationState;
import com.amazon.geo.client.navigation.PositionListener;
import com.amazon.geo.client.navigation.RerouteListener;
import com.amazon.geo.client.navigation.RoadListener;
import com.amazon.geo.client.navigation.Route;
import com.amazon.geo.client.navigation.RouteRequest;
import com.amazon.geo.client.navigation.ScheduleListener;
import com.amazon.geo.client.navigation.SessionListener;
import com.amazon.geo.client.navigation.SpeedLimitListener;
import com.amazon.geo.client.navigation.TripRequestListener;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: INavigation.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0005H&J\b\u0010\u0011\u001a\u00020\u0005H&J\u0014\u0010\u0012\u001a\u00020\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H&J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0005H&J\b\u0010\u0019\u001a\u00020\u0005H&J\b\u0010\u001a\u001a\u00020\u0005H&J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0012\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010 H&J\u0012\u0010!\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\"H&J\u0012\u0010#\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010$H&J\u0012\u0010%\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010&H&J\u0010\u0010'\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020(H&J\u0012\u0010)\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010*H&J\u0012\u0010+\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010,H&J\u0012\u0010-\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010.H&J\u0012\u0010/\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010*H&J\u0012\u00100\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010,H&J\u0012\u00101\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010.H&J\u0012\u00102\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010 H&J\u0012\u00103\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010$H&J\u0012\u00104\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010&H&J\u0010\u00105\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020(H&J\u0012\u00106\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\"H&J\u0010\u00107\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u000208H&J\u0010\u00109\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u000208H&J\u0010\u0010:\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020;H&J\u0010\u0010<\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020;H&J\u0010\u0010=\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020>H&J\u0010\u0010?\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020>H&J\u0010\u0010@\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020AH&J\u0010\u0010B\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020AH&J\u0010\u0010C\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020DH&J\u0010\u0010E\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020DH&J\u0010\u0010F\u001a\u00020\u00052\u0006\u0010G\u001a\u00020HH&¨\u0006IÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geo/routingv2/interfaces/INavigation;", "", "getState", "Lcom/amazon/geo/client/navigation/NavigationState;", "navigateRoute", "", "route", "Lcom/amazon/geo/client/navigation/Route;", "fetchRoutes", "routeRequest", "Lcom/amazon/geo/client/navigation/RouteRequest;", "fetchBatchRoutes", "request", "Lcom/amazon/geo/client/navigation/BatchFetchRequest;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/geo/client/navigation/BatchRoutesCallback;", "resumeNavigation", "pauseNavigation", "cancelNavigation", "reason", "Lcom/amazon/geo/client/navigation/NavigationCancellationReason;", "updateLocation", "location", "Lcom/amazon/geo/client/navigation/GPSLocation;", "onGpsSignalLost", "onGpsSignalFound", "onAppBackgrounded", "onAppForegrounded", "isNewInstance", "", "addLocationListener", "listener", "Lcom/amazon/geo/client/navigation/LocationListener;", "addScheduleListener", "Lcom/amazon/geo/client/navigation/ScheduleListener;", "addAnnouncementListener", "Lcom/amazon/geo/client/navigation/AnnouncementListener;", "addManeuverListener", "Lcom/amazon/geo/client/navigation/ManeuverListener;", "addLaneGuidanceListener", "Lcom/amazon/geo/client/navigation/LaneGuidanceListener;", "addSessionListener", "Lcom/amazon/geo/client/navigation/SessionListener;", "addTripRequestListener", "Lcom/amazon/geo/client/navigation/TripRequestListener;", "addPositionListener", "Lcom/amazon/geo/client/navigation/PositionListener;", "removeSessionListener", "removeTripRequestListener", "removePositionListener", "removeLocationListener", "removeAnnouncementListener", "removeManeuverListener", "removeLaneGuidanceListener", "removeScheduleListener", "addRoadListener", "Lcom/amazon/geo/client/navigation/RoadListener;", "removeRoadListener", "addGpsListener", "Lcom/amazon/geo/client/navigation/GpsListener;", "removeGpsListener", "addSpeedLimitListener", "Lcom/amazon/geo/client/navigation/SpeedLimitListener;", "removeSpeedLimitListener", "addRerouteListener", "Lcom/amazon/geo/client/navigation/RerouteListener;", "removeRerouteListener", "addEnhancementListener", "Lcom/amazon/geo/client/navigation/EnhancementListener;", "removeEnhancementListener", "updateAnnouncementLevel", "level", "Lcom/amazon/geo/client/navigation/AnnouncementLevel;", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface INavigation {

    /* JADX INFO: compiled from: INavigation.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void cancelNavigation$default(INavigation iNavigation, NavigationCancellationReason navigationCancellationReason, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancelNavigation");
        }
        if ((i2 & 1) != 0) {
            navigationCancellationReason = null;
        }
        iNavigation.cancelNavigation(navigationCancellationReason);
    }

    void addAnnouncementListener(AnnouncementListener listener);

    void addEnhancementListener(EnhancementListener listener);

    void addGpsListener(GpsListener listener);

    void addLaneGuidanceListener(LaneGuidanceListener listener);

    void addLocationListener(LocationListener listener);

    void addManeuverListener(ManeuverListener listener);

    void addPositionListener(PositionListener listener);

    void addRerouteListener(RerouteListener listener);

    void addRoadListener(RoadListener listener);

    void addScheduleListener(ScheduleListener listener);

    void addSessionListener(SessionListener listener);

    void addSpeedLimitListener(SpeedLimitListener listener);

    void addTripRequestListener(TripRequestListener listener);

    void cancelNavigation(NavigationCancellationReason reason);

    void fetchBatchRoutes(BatchFetchRequest request, BatchRoutesCallback callback);

    void fetchRoutes(RouteRequest routeRequest);

    NavigationState getState();

    void navigateRoute(Route route);

    void onAppBackgrounded();

    void onAppForegrounded(boolean isNewInstance);

    void onGpsSignalFound();

    void onGpsSignalLost();

    void pauseNavigation();

    void removeAnnouncementListener(AnnouncementListener listener);

    void removeEnhancementListener(EnhancementListener listener);

    void removeGpsListener(GpsListener listener);

    void removeLaneGuidanceListener(LaneGuidanceListener listener);

    void removeLocationListener(LocationListener listener);

    void removeManeuverListener(ManeuverListener listener);

    void removePositionListener(PositionListener listener);

    void removeRerouteListener(RerouteListener listener);

    void removeRoadListener(RoadListener listener);

    void removeScheduleListener(ScheduleListener listener);

    void removeSessionListener(SessionListener listener);

    void removeSpeedLimitListener(SpeedLimitListener listener);

    void removeTripRequestListener(TripRequestListener listener);

    void resumeNavigation();

    void updateAnnouncementLevel(AnnouncementLevel level);

    void updateLocation(GPSLocation location);
}
