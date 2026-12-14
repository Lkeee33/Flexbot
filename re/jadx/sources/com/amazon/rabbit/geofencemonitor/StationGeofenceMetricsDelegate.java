package com.amazon.rabbit.geofencemonitor;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;

/* JADX INFO: compiled from: StationGeofenceMetricsDelegate.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/geofencemonitor/StationGeofenceMetricsDelegate;", "", "recordGeofenceMonitoringStarted", "", TypedValues.CycleType.S_WAVE_PHASE, "Lcom/amazon/rabbit/geofencemonitor/GeofencePhase;", "recordGeofenceMonitoringStopped", "recordDriverExitedGeofence", "recordDriverEnteredGeofence", "recordGeofenceModalShown", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StationGeofenceMetricsDelegate {

    /* JADX INFO: compiled from: StationGeofenceMetricsDelegate.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void recordDriverEnteredGeofence$default(StationGeofenceMetricsDelegate stationGeofenceMetricsDelegate, GeofencePhase geofencePhase, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordDriverEnteredGeofence");
        }
        if ((i2 & 1) != 0) {
            geofencePhase = null;
        }
        stationGeofenceMetricsDelegate.recordDriverEnteredGeofence(geofencePhase);
    }

    static /* synthetic */ void recordDriverExitedGeofence$default(StationGeofenceMetricsDelegate stationGeofenceMetricsDelegate, GeofencePhase geofencePhase, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordDriverExitedGeofence");
        }
        if ((i2 & 1) != 0) {
            geofencePhase = null;
        }
        stationGeofenceMetricsDelegate.recordDriverExitedGeofence(geofencePhase);
    }

    static /* synthetic */ void recordGeofenceModalShown$default(StationGeofenceMetricsDelegate stationGeofenceMetricsDelegate, GeofencePhase geofencePhase, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordGeofenceModalShown");
        }
        if ((i2 & 1) != 0) {
            geofencePhase = null;
        }
        stationGeofenceMetricsDelegate.recordGeofenceModalShown(geofencePhase);
    }

    static /* synthetic */ void recordGeofenceMonitoringStarted$default(StationGeofenceMetricsDelegate stationGeofenceMetricsDelegate, GeofencePhase geofencePhase, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordGeofenceMonitoringStarted");
        }
        if ((i2 & 1) != 0) {
            geofencePhase = null;
        }
        stationGeofenceMetricsDelegate.recordGeofenceMonitoringStarted(geofencePhase);
    }

    static /* synthetic */ void recordGeofenceMonitoringStopped$default(StationGeofenceMetricsDelegate stationGeofenceMetricsDelegate, GeofencePhase geofencePhase, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordGeofenceMonitoringStopped");
        }
        if ((i2 & 1) != 0) {
            geofencePhase = null;
        }
        stationGeofenceMetricsDelegate.recordGeofenceMonitoringStopped(geofencePhase);
    }

    void recordDriverEnteredGeofence(GeofencePhase phase);

    void recordDriverExitedGeofence(GeofencePhase phase);

    void recordGeofenceModalShown(GeofencePhase phase);

    void recordGeofenceMonitoringStarted(GeofencePhase phase);

    void recordGeofenceMonitoringStopped(GeofencePhase phase);
}
