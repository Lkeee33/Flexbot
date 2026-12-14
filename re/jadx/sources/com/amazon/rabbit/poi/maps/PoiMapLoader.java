package com.amazon.rabbit.poi.maps;

import androidx.annotation.UiThread;
import com.amazon.lmmaps.poisearch.PointOfInterestRequest;
import com.amazon.lmmaps.poisearch.TripOption;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: PoiMapLoader.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J7\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u0004\u0012\u00020\b0\u0004H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/poi/maps/PoiMapLoader;", "Lcom/amazon/rabbit/poi/maps/PoiMapRenderer;", "Lcom/amazon/lmmaps/poisearch/PointOfInterestRequest;", "request", "Lkotlin/Function1;", "Lkotlin/Result;", "", "Lcom/amazon/lmmaps/poisearch/TripOption;", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "loadPoi", "(Lcom/amazon/lmmaps/poisearch/PointOfInterestRequest;Lkotlin/jvm/functions/Function1;)V", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@UiThread
public interface PoiMapLoader extends PoiMapRenderer {
    void loadPoi(PointOfInterestRequest request, Function1<? super Result<? extends List<TripOption>>, Unit> callback);
}
