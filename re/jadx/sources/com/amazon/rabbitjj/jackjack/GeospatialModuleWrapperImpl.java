package com.amazon.rabbitjj.jackjack;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.geospatial.itinerary.Geospatial;
import com.amazon.geospatial.module.GeospatialModule;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeospatialModuleWrapper.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/GeospatialModuleWrapperImpl;", "Lcom/amazon/rabbitjj/jackjack/GeospatialModuleWrapper;", "<init>", "()V", "geospatial", "Lcom/amazon/geospatial/itinerary/Geospatial;", "getGeospatial", "()Lcom/amazon/geospatial/itinerary/Geospatial;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeospatialModuleWrapperImpl implements GeospatialModuleWrapper {
    public static final int $stable = 0;

    @Override // com.amazon.rabbitjj.jackjack.GeospatialModuleWrapper
    public Geospatial getGeospatial() {
        return GeospatialModule.INSTANCE.getGeospatial();
    }
}
