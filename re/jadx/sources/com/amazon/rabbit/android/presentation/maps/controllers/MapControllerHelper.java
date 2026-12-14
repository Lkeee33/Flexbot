package com.amazon.rabbit.android.presentation.maps.controllers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.maps.visual.model.GeospatialVisualsFlags;
import com.amazon.rabbit.android.map.MapsGate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapControllerHelper.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/maps/controllers/MapControllerHelper;", "", "<init>", "()V", "createGeospatialVisualsFlags", "Lcom/amazon/maps/visual/model/GeospatialVisualsFlags;", "mapsGate", "Lcom/amazon/rabbit/android/map/MapsGate;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapControllerHelper {
    public static final int $stable = 0;
    public static final MapControllerHelper INSTANCE = new MapControllerHelper();

    private MapControllerHelper() {
    }

    public final GeospatialVisualsFlags createGeospatialVisualsFlags(MapsGate mapsGate) {
        Intrinsics.checkNotNullParameter(mapsGate, "mapsGate");
        return new GeospatialVisualsFlags(mapsGate.isBuildingEntrancesEnabled(), mapsGate.isParcelAccessesEnabled(), mapsGate.isAlternativeParkingGuidanceEnabled());
    }
}
