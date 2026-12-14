package com.amazon.geospatial.poi;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PoiLoader.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0004\b\b\u0010\tJ&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/poi/PoiLoader;", "", "loadPois", "Lkotlin/Result;", "", "Lcom/amazon/geospatial/poi/PoiTravelData;", "request", "Lcom/amazon/geospatial/poi/LoadPoiRequest;", "loadPois-gIAlu-s", "(Lcom/amazon/geospatial/poi/LoadPoiRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unlockFuelCard", "", "poiTravelData", "vehicleVin", "", "unlockFuelCard-0E7RQCE", "(Lcom/amazon/geospatial/poi/PoiTravelData;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PoiLoader {
    /* JADX INFO: renamed from: loadPois-gIAlu-s, reason: not valid java name */
    Object mo12186loadPoisgIAlus(LoadPoiRequest loadPoiRequest, Continuation<? super Result<? extends List<PoiTravelData>>> continuation);

    /* JADX INFO: renamed from: unlockFuelCard-0E7RQCE, reason: not valid java name */
    Object mo12187unlockFuelCard0E7RQCE(PoiTravelData poiTravelData, String str, Continuation<? super Result<Unit>> continuation);
}
