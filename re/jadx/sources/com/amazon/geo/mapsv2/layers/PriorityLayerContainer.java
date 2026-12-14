package com.amazon.geo.mapsv2.layers;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: PriorityLayerContainer.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/geo/mapsv2/layers/PriorityLayerContainer;", "", "<init>", "()V", "jcTilesLayer", "", "", "getJcTilesLayer", "()Ljava/util/List;", "polylineLayer", "getPolylineLayer", "uTurnLayer", "getUTurnLayer", "routeEndMarkerLayer", "getRouteEndMarkerLayer", "parkingLocationLayer", "getParkingLocationLayer", "geospatialVisualsLayer", "getGeospatialVisualsLayer", "Labels", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PriorityLayerContainer {
    public static final PriorityLayerContainer INSTANCE = new PriorityLayerContainer();
    private static final List<String> jcTilesLayer = CollectionsKt__CollectionsJVMKt.listOf(Labels.MAPBOX_LOCATION);
    private static final List<String> polylineLayer = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{Labels.STATE_LABEL, Labels.ADMIN_LABEL_STATE, Labels.ROAD_LABEL, Labels.ROAD_LABEL_SMALL, Labels.ROAD_LABEL_MEDIUM, Labels.ROAD_LABEL_LARGE, Labels.ROAD_NAME_LOW_ZOOM, Labels.MAPBOX_LOCATION});
    private static final List<String> uTurnLayer = CollectionsKt__CollectionsJVMKt.listOf(Labels.MAPBOX_LOCATION);
    private static final List<String> routeEndMarkerLayer = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"traffic-layer", Labels.MAPBOX_LOCATION});
    private static final List<String> parkingLocationLayer = CollectionsKt__CollectionsJVMKt.listOf(Labels.MAPBOX_LOCATION);
    private static final List<String> geospatialVisualsLayer = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{Labels.MAPBOX_LOCATION, Labels.MAPBOX_LOCATION_FOREGROUND, Labels.MAPBOX_ANNOTATIONS});

    /* JADX INFO: compiled from: PriorityLayerContainer.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/geo/mapsv2/layers/PriorityLayerContainer$Labels;", "", "<init>", "()V", "STATE_LABEL", "", "ADMIN_LABEL_STATE", "ROAD_LABEL", "ROAD_LABEL_SMALL", "ROAD_LABEL_MEDIUM", "ROAD_LABEL_LARGE", "ROAD_NAME_LOW_ZOOM", "TRAFFIC_LAYER", "MAPBOX_LOCATION", "MAPBOX_LOCATION_FOREGROUND", "MAPBOX_ANNOTATIONS", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Labels {
        public static final String ADMIN_LABEL_STATE = "adminlabel_state";
        public static final Labels INSTANCE = new Labels();
        public static final String MAPBOX_ANNOTATIONS = "com.mapbox.annotations.points";
        public static final String MAPBOX_LOCATION = "mapbox-location";
        public static final String MAPBOX_LOCATION_FOREGROUND = "mapbox-location-foreground-layer";
        public static final String ROAD_LABEL = "road-label";
        public static final String ROAD_LABEL_LARGE = "road-label-large";
        public static final String ROAD_LABEL_MEDIUM = "road-label-medium";
        public static final String ROAD_LABEL_SMALL = "road-label-small";
        public static final String ROAD_NAME_LOW_ZOOM = "roadname_low-zoom";
        public static final String STATE_LABEL = "statelabel";
        public static final String TRAFFIC_LAYER = "traffic-layer";

        private Labels() {
        }
    }

    private PriorityLayerContainer() {
    }

    public final List<String> getGeospatialVisualsLayer() {
        return geospatialVisualsLayer;
    }

    public final List<String> getJcTilesLayer() {
        return jcTilesLayer;
    }

    public final List<String> getParkingLocationLayer() {
        return parkingLocationLayer;
    }

    public final List<String> getPolylineLayer() {
        return polylineLayer;
    }

    public final List<String> getRouteEndMarkerLayer() {
        return routeEndMarkerLayer;
    }

    public final List<String> getUTurnLayer() {
        return uTurnLayer;
    }
}
