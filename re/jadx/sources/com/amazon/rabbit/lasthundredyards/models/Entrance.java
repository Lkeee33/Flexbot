package com.amazon.rabbit.lasthundredyards.models;

import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import kotlin.Metadata;

/* JADX INFO: compiled from: Place.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/Entrance;", "", "id", "", "getId", "()Ljava/lang/String;", HandleDeliveryExceptionTask.KEY_BUILDING_ID, "getBuildingId", "geocode", "Lcom/amazon/rabbit/lasthundredyards/models/Geocode;", "getGeocode", "()Lcom/amazon/rabbit/lasthundredyards/models/Geocode;", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Entrance {
    String getBuildingId();

    Geocode getGeocode();

    String getId();
}
