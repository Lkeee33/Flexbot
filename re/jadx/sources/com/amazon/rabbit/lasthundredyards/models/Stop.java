package com.amazon.rabbit.lasthundredyards.models;

import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: Stop.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0012\u0010\u0015\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000eR\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u0004\u0018\u00010 X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0016\u0010#\u001a\u0004\u0018\u00010$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/Stop;", "", "id", "", "getId", "()Ljava/lang/String;", "location", "Lcom/amazon/rabbit/lasthundredyards/models/Location;", "getLocation", "()Lcom/amazon/rabbit/lasthundredyards/models/Location;", MagicStopsDaoConstants.TABLE_SUBSTOPS, "", "Lcom/amazon/rabbit/lasthundredyards/models/Substop;", "getSubstops", "()Ljava/util/List;", "timeWindowForDisplay", "Lcom/amazon/rabbit/lasthundredyards/models/TimeWindow;", "getTimeWindowForDisplay", "()Lcom/amazon/rabbit/lasthundredyards/models/TimeWindow;", "actionWindow", "getActionWindow", "sequenceNumber", "", "getSequenceNumber", "()I", "places", "Lcom/amazon/rabbit/lasthundredyards/models/Place;", "getPlaces", "dueSoonOffsetMinutes", "getDueSoonOffsetMinutes", "()Ljava/lang/Integer;", "geoCodeForMapPin", "Lcom/amazon/rabbit/lasthundredyards/models/Geocode;", "getGeoCodeForMapPin", "()Lcom/amazon/rabbit/lasthundredyards/models/Geocode;", "enhancedVisibilityConfig", "Lcom/amazon/rabbit/lasthundredyards/models/StopEnhancedVisibilityConfig;", "getEnhancedVisibilityConfig", "()Lcom/amazon/rabbit/lasthundredyards/models/StopEnhancedVisibilityConfig;", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Stop {

    /* JADX INFO: compiled from: Stop.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static StopEnhancedVisibilityConfig getEnhancedVisibilityConfig(Stop stop) {
            return Stop.super.getEnhancedVisibilityConfig();
        }

        @Deprecated
        public static List<Place> getPlaces(Stop stop) {
            return Stop.super.getPlaces();
        }
    }

    TimeWindow getActionWindow();

    Integer getDueSoonOffsetMinutes();

    default StopEnhancedVisibilityConfig getEnhancedVisibilityConfig() {
        return null;
    }

    Geocode getGeoCodeForMapPin();

    String getId();

    Location getLocation();

    default List<Place> getPlaces() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    int getSequenceNumber();

    List<Substop> getSubstops();

    TimeWindow getTimeWindowForDisplay();
}
