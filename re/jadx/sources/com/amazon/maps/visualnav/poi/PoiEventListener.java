package com.amazon.maps.visualnav.poi;

import com.amazon.geospatial.poi.PoiTravelData;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiEventListener.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0016\u0010\n\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visualnav/poi/PoiEventListener;", "", "onPoiSelected", "", "poiTravelData", "Lcom/amazon/geospatial/poi/PoiTravelData;", "onPoiDeselected", "onPoiError", "error", "Lcom/amazon/maps/visualnav/poi/PoiError;", "onPoiFetched", "", "onNavigateToPoiClicked", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PoiEventListener {

    /* JADX INFO: compiled from: PoiEventListener.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @Deprecated
        public static void onNavigateToPoiClicked(PoiEventListener poiEventListener, PoiTravelData poiTravelData) {
            Intrinsics.checkNotNullParameter(poiTravelData, "poiTravelData");
            PoiEventListener.super.onNavigateToPoiClicked(poiTravelData);
        }

        @Deprecated
        public static void onPoiFetched(PoiEventListener poiEventListener, List<PoiTravelData> poiTravelData) {
            Intrinsics.checkNotNullParameter(poiTravelData, "poiTravelData");
            PoiEventListener.super.onPoiFetched(poiTravelData);
        }
    }

    @Deprecated
    default void onNavigateToPoiClicked(PoiTravelData poiTravelData) {
        Intrinsics.checkNotNullParameter(poiTravelData, "poiTravelData");
    }

    void onPoiDeselected();

    void onPoiError(PoiError error);

    default void onPoiFetched(List<PoiTravelData> poiTravelData) {
        Intrinsics.checkNotNullParameter(poiTravelData, "poiTravelData");
    }

    void onPoiSelected(PoiTravelData poiTravelData);
}
