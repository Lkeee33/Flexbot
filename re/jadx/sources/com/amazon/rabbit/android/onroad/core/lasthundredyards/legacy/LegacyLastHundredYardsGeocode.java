package com.amazon.rabbit.android.onroad.core.lasthundredyards.legacy;

import com.amazon.rabbit.lasthundredyards.models.Geocode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegacyLastHundredYardsAddress.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/lasthundredyards/legacy/LegacyLastHundredYardsGeocode;", "Lcom/amazon/rabbit/lasthundredyards/models/Geocode;", "legacyGeocode", "Lcom/amazon/rabbit/android/data/ptrs/model/trlocation/Geocode;", "Lcom/amazon/rabbit/android/onroad/core/lasthundredyards/legacy/LegacyGeocode;", "<init>", "(Lcom/amazon/rabbit/android/data/ptrs/model/trlocation/Geocode;)V", "latitude", "", "getLatitude", "()D", "longitude", "getLongitude", "scope", "", "getScope", "()I", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LegacyLastHundredYardsGeocode implements Geocode {
    private final com.amazon.rabbit.android.data.ptrs.model.trlocation.Geocode legacyGeocode;

    public LegacyLastHundredYardsGeocode(com.amazon.rabbit.android.data.ptrs.model.trlocation.Geocode legacyGeocode) {
        Intrinsics.checkNotNullParameter(legacyGeocode, "legacyGeocode");
        this.legacyGeocode = legacyGeocode;
    }

    @Override // com.amazon.rabbit.lasthundredyards.models.Geocode
    public double getLatitude() {
        Double latitude = this.legacyGeocode.latitude;
        Intrinsics.checkNotNullExpressionValue(latitude, "latitude");
        return latitude.doubleValue();
    }

    @Override // com.amazon.rabbit.lasthundredyards.models.Geocode
    public double getLongitude() {
        Double longitude = this.legacyGeocode.longitude;
        Intrinsics.checkNotNullExpressionValue(longitude, "longitude");
        return longitude.doubleValue();
    }

    @Override // com.amazon.rabbit.lasthundredyards.models.Geocode
    public int getScope() {
        return this.legacyGeocode.scope;
    }
}
