package com.amazon.rabbit.poi.maps;

import android.app.PendingIntent;
import androidx.annotation.UiThread;
import com.amazon.lmmaps.poisearch.TripOption;
import com.amazon.nav.triprequest.TripRequestCallback;
import com.amazon.nav.triprequest.TripRequestMetadata;
import com.amazon.nav.triprequest.TripRequestOptions;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.google.android.gms.common.internal.BaseGmsClient;
import kotlin.Metadata;

/* JADX INFO: compiled from: PoiRouteLoader.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J$\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\b\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/poi/maps/PoiRouteLoader;", "Lcom/amazon/rabbit/poi/maps/PoiMapRenderer;", "requestRouteWithPoi", "Lcom/amazon/nav/triprequest/TripRequestMetadata;", "includePoi", "", "tripRequestOptions", "Lcom/amazon/nav/triprequest/TripRequestOptions;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/nav/triprequest/TripRequestCallback;", "navigateTo", "tripOption", "Lcom/amazon/lmmaps/poisearch/TripOption;", BaseGmsClient.KEY_PENDING_INTENT, "Landroid/app/PendingIntent;", "prepareToNavigateSelection", "", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@UiThread
public interface PoiRouteLoader extends PoiMapRenderer {
    TripRequestMetadata navigateTo(TripOption tripOption, TripRequestCallback callback, PendingIntent pendingIntent);

    void prepareToNavigateSelection();

    TripRequestMetadata requestRouteWithPoi(boolean includePoi, TripRequestOptions tripRequestOptions, TripRequestCallback callback);
}
