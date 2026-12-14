package com.amazon.rabbit.poi.brics.poiexecutor;

import com.amazon.lmmaps.poisearch.PointOfInterest;
import com.amazon.nav.triprequest.TripRequestOptions;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import kotlin.Metadata;

/* JADX INFO: compiled from: PoiExecutorContract.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiNavigation;", "", "startNavigationToPOI", "", "poi", "Lcom/amazon/lmmaps/poisearch/PointOfInterest;", "tripRequestOptions", "Lcom/amazon/nav/triprequest/TripRequestOptions;", "rabbitMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "poiNavigationCompletedSuccess", "poiNavigationCanceled", "selectPoi", "clearPoiSelection", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PoiNavigation {
    void clearPoiSelection();

    void poiNavigationCanceled(PointOfInterest poi);

    void poiNavigationCompletedSuccess(PointOfInterest poi);

    void selectPoi(PointOfInterest poi);

    void startNavigationToPOI(PointOfInterest poi, TripRequestOptions tripRequestOptions, RabbitMetric rabbitMetric);
}
