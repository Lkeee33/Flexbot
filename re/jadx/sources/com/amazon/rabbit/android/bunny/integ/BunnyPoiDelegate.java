package com.amazon.rabbit.android.bunny.integ;

import com.amazon.geospatial.poi.PointOfInterestInfo;
import com.amazon.rabbit.android.bunny.data.PoiDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: BunnyPoiDelegate.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H\u0016J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/bunny/integ/BunnyPoiDelegate;", "Lcom/amazon/rabbit/android/bunny/data/PoiDelegate;", "<init>", "()V", "_activePoi", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/amazon/geospatial/poi/PointOfInterestInfo;", "activePoi", "getActivePoi", "()Lcom/amazon/geospatial/poi/PointOfInterestInfo;", "poiNavigationStarted", "", "poi", "poiNavigationEnded", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BunnyPoiDelegate implements PoiDelegate {
    private final MutableStateFlow<PointOfInterestInfo> _activePoi = StateFlowKt.MutableStateFlow(null);

    @Override // com.amazon.rabbit.android.bunny.data.PoiDelegate
    public PointOfInterestInfo getActivePoi() {
        return this._activePoi.getValue();
    }

    @Override // com.amazon.rabbit.android.bunny.data.PoiDelegate
    public void poiNavigationEnded(PointOfInterestInfo poi) {
        Intrinsics.checkNotNullParameter(poi, "poi");
        this._activePoi.setValue(null);
    }

    @Override // com.amazon.rabbit.android.bunny.data.PoiDelegate
    public void poiNavigationStarted(PointOfInterestInfo poi) {
        Intrinsics.checkNotNullParameter(poi, "poi");
        this._activePoi.setValue(poi);
    }
}
