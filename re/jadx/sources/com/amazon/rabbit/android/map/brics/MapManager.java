package com.amazon.rabbit.android.map.brics;

import com.amazon.rabbit.android.map.AddressPlaceInfo;
import com.amazon.rabbit.android.map.LatLng;
import com.amazon.rabbit.android.presentation.reactnative.SandboxScenarioBroadcastReceiver;
import com.facebook.react.uimanager.ViewProps;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MapManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H&J0\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&J0\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0013H&J \u0010\u0017\u001a\u00020\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0013H&J\u0016\u0010\u001b\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0019H&¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/map/brics/MapManager;", "", "addLayer", "", "tag", "", SandboxScenarioBroadcastReceiver.EXTRA_LAYER, "Lcom/amazon/rabbit/android/map/brics/MapLayer;", "removeLayer", "replaceLayer", "oldLayer", "newLayer", "replaceLayerWithTarget", "selectedStop", "Lcom/amazon/rabbit/android/map/LatLng;", "userZoomLevelSet", "", "setSafeArea", ViewProps.LEFT, "", ViewProps.TOP, ViewProps.RIGHT, ViewProps.BOTTOM, "fitBounds", "points", "", ViewProps.PADDING, "setBuildingOutline", "addressPlaceInfoList", "Lcom/amazon/rabbit/android/map/AddressPlaceInfo;", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MapManager {

    /* JADX INFO: compiled from: MapManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void fitBounds$default(MapManager mapManager, List list, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fitBounds");
        }
        if ((i3 & 2) != 0) {
            i2 = 250;
        }
        mapManager.fitBounds(list, i2);
    }

    static /* synthetic */ void setSafeArea$default(MapManager mapManager, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSafeArea");
        }
        if ((i6 & 1) != 0) {
            i2 = 0;
        }
        if ((i6 & 2) != 0) {
            i3 = 0;
        }
        if ((i6 & 4) != 0) {
            i4 = 0;
        }
        if ((i6 & 8) != 0) {
            i5 = 0;
        }
        mapManager.setSafeArea(i2, i3, i4, i5);
    }

    void addLayer(String tag, MapLayer layer);

    void fitBounds(List<LatLng> points, int padding);

    void removeLayer(String tag, MapLayer layer);

    void replaceLayer(String tag, MapLayer oldLayer, MapLayer newLayer);

    void replaceLayerWithTarget(String tag, MapLayer oldLayer, MapLayer newLayer, LatLng selectedStop, boolean userZoomLevelSet);

    void setBuildingOutline(List<AddressPlaceInfo> addressPlaceInfoList);

    void setSafeArea(int left, int top, int right, int bottom);
}
