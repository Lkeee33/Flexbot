package com.amazon.maps.visual.internal;

import com.amazon.maps.visual.AddressIdPlaceIdInfo;
import com.amazon.maps.visual.BuildingOutline;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: IOutlineFactoryDelegate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J0\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H&J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\fH&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/internal/IOutlineFactoryDelegate;", "", "getBuildingOutline", "Lcom/amazon/maps/visual/BuildingOutline;", "addressIdPlaceIdInfo", "", "Lcom/amazon/maps/visual/AddressIdPlaceIdInfo;", "recordSummaryMetric", "", "success", "", "reason", "", "duration", "", "buildingOutlinesReceived", "", "buildingOutlinesRequested", "recordDetailMetrics", "buildingOutline", "outlined", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IOutlineFactoryDelegate {
    BuildingOutline getBuildingOutline(List<AddressIdPlaceIdInfo> addressIdPlaceIdInfo);

    void recordDetailMetrics(BuildingOutline buildingOutline, String outlined);

    void recordSummaryMetric(boolean success, String reason, double duration, int buildingOutlinesReceived, int buildingOutlinesRequested);
}
