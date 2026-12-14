package com.amazon.maps.visual.style.feature;

import com.amazon.maps.visual.style.source.GeoJsonStyleSource;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.ViewProps;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: FeatureLayerManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fH&J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0004H&J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\nH&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/style/feature/FeatureLayerManager;", "", "getFeatureLayers", "", "Lcom/amazon/maps/visual/style/feature/FeatureLayer;", "addFeatureLayer", "", "feature", "setLayerActive", "layerId", "", AppStateModule.APP_STATE_ACTIVE, "", "setLayerVisible", ViewProps.VISIBLE, "updateFeatureLayer", "updatedFeatureLayer", "updateSourceData", "sourceId", "data", "Lcom/amazon/maps/visual/style/source/GeoJsonStyleSource$GeoJsonData;", "removeFeatureLayer", "featureId", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FeatureLayerManager {
    void addFeatureLayer(FeatureLayer feature);

    List<FeatureLayer> getFeatureLayers();

    void removeFeatureLayer(FeatureLayer feature);

    void removeFeatureLayer(String featureId);

    void setLayerActive(String layerId, boolean active);

    void setLayerVisible(String layerId, boolean visible);

    void updateFeatureLayer(FeatureLayer updatedFeatureLayer);

    void updateSourceData(String sourceId, GeoJsonStyleSource.GeoJsonData data);
}
