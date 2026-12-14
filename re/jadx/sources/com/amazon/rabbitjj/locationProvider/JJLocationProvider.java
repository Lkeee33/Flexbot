package com.amazon.rabbitjj.locationProvider;

import com.amazon.location.model.Location;
import kotlin.Metadata;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: JJLocationProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0004H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/locationProvider/JJLocationProvider;", "", "locationFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/amazon/location/model/Location;", "getLocationFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "getLocation", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface JJLocationProvider {
    Location getLocation();

    SharedFlow<Location> getLocationFlow();
}
