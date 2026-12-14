package com.amazon.geo.client.navigation;

/* JADX INFO: loaded from: classes24.dex */
public abstract class TripSessionListener {
    public abstract void onNavigationArriving(DestinationSideOfStreet destinationSideOfStreet);

    public abstract void onNavigationBegin(Route route);

    public abstract void onNavigationCancel(Route route);

    public abstract void onNavigationError(NavigationFetchError navigationFetchError);

    public abstract void onNavigationFinish(Route route);

    public abstract void onNavigationIsNearDestination();

    public abstract void onNavigationMovedAwayFromDestination();

    public abstract void onNavigationPause(Route route);

    public abstract void onNavigationResume(Route route);

    public abstract void onTelemetryMetrics(TelemetryMetrics telemetryMetrics);

    public abstract void onTrackerMetrics(TrackerMetrics trackerMetrics);

    public abstract void onTripNavigationBegin(Route route, MetricsConfig metricsConfig);
}
