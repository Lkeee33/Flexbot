package com.amazon.maps.visualnav;

import androidx.core.app.NotificationCompat;
import com.amazon.lastmile.geospatial.poi.PoiEventManagerProvider;
import com.amazon.lastmile.geospatial.poi.models.NavigationStopReason;
import com.amazon.maps.visual.model.Map;
import com.amazon.maps.visualnav.poi.PoiManager;
import com.amazon.maps.visualnav.walking.WalkingPathManager;
import com.amazon.nav.navigation.Navigation;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WayfindingMap.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visualnav/WayfindingMap;", "Lcom/amazon/maps/visual/model/Map;", "Lcom/amazon/maps/visualnav/VisualNavigationDelegate;", "Lcom/amazon/maps/visualnav/poi/PoiManager;", "Lcom/amazon/maps/visualnav/walking/WalkingPathManager;", NotificationCompat.CATEGORY_NAVIGATION, "Lcom/amazon/nav/navigation/Navigation;", "getNavigation", "()Lcom/amazon/nav/navigation/Navigation;", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WayfindingMap extends Map, VisualNavigationDelegate, PoiManager, WalkingPathManager {

    /* JADX INFO: compiled from: WayfindingMap.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean deselectPoi(WayfindingMap wayfindingMap) {
            return WayfindingMap.super.deselectPoi();
        }

        @Deprecated
        @Deprecated
        public static void onNavigationStopped(WayfindingMap wayfindingMap) {
            WayfindingMap.super.onNavigationStopped();
        }

        @Deprecated
        public static void onNavigationStopped(WayfindingMap wayfindingMap, NavigationStopReason navigationStopReason) {
            WayfindingMap.super.onNavigationStopped(navigationStopReason);
        }

        @Deprecated
        public static boolean selectPoi(WayfindingMap wayfindingMap, String poiId) {
            Intrinsics.checkNotNullParameter(poiId, "poiId");
            return WayfindingMap.super.selectPoi(poiId);
        }

        @Deprecated
        public static void setPoiEventManagerProvider(WayfindingMap wayfindingMap, PoiEventManagerProvider poiEventManagerProvider) {
            WayfindingMap.super.setPoiEventManagerProvider(poiEventManagerProvider);
        }
    }

    Navigation getNavigation();
}
