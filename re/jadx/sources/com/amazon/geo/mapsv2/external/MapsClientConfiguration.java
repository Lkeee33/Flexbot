package com.amazon.geo.mapsv2.external;

import com.amazon.majixplatform.featureflag.FeatureTreatment;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: MapsClientConfiguration.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0003H&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/amazon/geo/mapsv2/external/MapsClientConfiguration;", "", "isTurnByTurnNavigationEnabled", "", "countryCode", "", "isOfflineMapsEnabled", "isMapsFollowMeNavigationEnabled", "isGraduatedNavigationEnabled", "isMMoTWalkerpathNavigationEnabled", "getEligibleScopeListForGraduatedNavigation", "", "", "isRoutePrefetchEnabled", "isMapsBuildingOutlinesEnabled", "isRenderBuildingHighlightOnLastHundredYardsEnabled", "isRenderBuildingHighlightOnNavBRIC", "isFuelStopOptimizationEnabled", "getFuelStopScenario", "Lcom/amazon/majixplatform/featureflag/FeatureTreatment;", "isOnMapWidgetsEnabled", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MapsClientConfiguration {
    List<Integer> getEligibleScopeListForGraduatedNavigation();

    FeatureTreatment getFuelStopScenario();

    boolean isFuelStopOptimizationEnabled();

    boolean isGraduatedNavigationEnabled();

    boolean isMMoTWalkerpathNavigationEnabled();

    boolean isMapsBuildingOutlinesEnabled();

    boolean isMapsFollowMeNavigationEnabled();

    boolean isOfflineMapsEnabled();

    boolean isOnMapWidgetsEnabled();

    boolean isRenderBuildingHighlightOnLastHundredYardsEnabled();

    boolean isRenderBuildingHighlightOnNavBRIC();

    boolean isRoutePrefetchEnabled();

    boolean isTurnByTurnNavigationEnabled();

    @Deprecated
    boolean isTurnByTurnNavigationEnabled(String countryCode);
}
