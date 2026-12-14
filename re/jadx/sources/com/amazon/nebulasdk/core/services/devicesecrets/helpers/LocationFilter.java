package com.amazon.nebulasdk.core.services.devicesecrets.helpers;

import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.lastmile.logger.LogExtensionsKt;
import com.amazon.lastmile.logger.LogLevel;
import com.amazon.lastmile.logger.Logger;
import com.amazon.nebulasdk.data.model.TrsSecureDeliveryCapabilities;
import com.amazon.nebulasdk.gateways.model.Location;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationFilter.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u00052\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/nebulasdk/core/services/devicesecrets/helpers/LocationFilter;", "", "<init>", "()V", "filterLocationMaps", "", "", "Lcom/amazon/nebulasdk/gateways/model/Location;", "Lcom/amazon/nebulasdk/data/model/TrsSecureDeliveryCapabilities;", "listOfLocationToUniqueIdAndCapabilitiesMaps", "existingUniqueIds", "", "", "uniqueIdsToBeRemoved", "", "maxTrsPerLocation", "", "(Ljava/util/List;Ljava/util/Set;Ljava/util/Set;Ljava/lang/Integer;)Ljava/util/List;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationFilter {
    @Inject
    public LocationFilter() {
    }

    public static /* synthetic */ List filterLocationMaps$default(LocationFilter locationFilter, List list, Set set, Set set2, Integer num, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            num = null;
        }
        return locationFilter.filterLocationMaps(list, set, set2, num);
    }

    public final List<Map<Location, TrsSecureDeliveryCapabilities>> filterLocationMaps(List<? extends Map<Location, TrsSecureDeliveryCapabilities>> listOfLocationToUniqueIdAndCapabilitiesMaps, Set<String> existingUniqueIds, Set<String> uniqueIdsToBeRemoved, Integer maxTrsPerLocation) {
        Object obj;
        Intrinsics.checkNotNullParameter(listOfLocationToUniqueIdAndCapabilitiesMaps, "listOfLocationToUniqueIdAndCapabilitiesMaps");
        Intrinsics.checkNotNullParameter(existingUniqueIds, "existingUniqueIds");
        Intrinsics.checkNotNullParameter(uniqueIdsToBeRemoved, "uniqueIdsToBeRemoved");
        uniqueIdsToBeRemoved.addAll(existingUniqueIds);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listOfLocationToUniqueIdAndCapabilitiesMaps.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = map.entrySet().iterator();
            while (true) {
                obj = null;
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                Location location = (Location) entry.getKey();
                TrsSecureDeliveryCapabilities trsSecureDeliveryCapabilities = (TrsSecureDeliveryCapabilities) entry.getValue();
                List<String> trIds = trsSecureDeliveryCapabilities.getTrIds();
                List<String> list = trIds;
                if (list != null && !list.isEmpty()) {
                    List<String> secureDeliveryCapabilities = trsSecureDeliveryCapabilities.getSecureDeliveryCapabilities();
                    if (secureDeliveryCapabilities == null) {
                        secureDeliveryCapabilities = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<String> list2 = trIds;
                    uniqueIdsToBeRemoved.removeAll(CollectionsKt___CollectionsKt.toSet(list2));
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : list2) {
                        if (!existingUniqueIds.contains((String) obj2)) {
                            arrayList3.add(obj2);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        if (maxTrsPerLocation == null || arrayList3.size() <= maxTrsPerLocation.intValue()) {
                            obj = TuplesKt.to(location, new TrsSecureDeliveryCapabilities(arrayList3, secureDeliveryCapabilities));
                        } else {
                            String logger = LogExtensionsKt.getLogger(this);
                            LogLevel logLevel = LogLevel.WARN;
                            int level = logLevel.getLevel();
                            Logger.Companion companion = Logger.INSTANCE;
                            if (level >= companion.getMinLevel().getLevel()) {
                                companion.getLoggingStrategy().logMessage(logLevel, logger, Transition$$ExternalSyntheticLambda2.m(AudioConfigUtil$$ExternalSyntheticOutline1.m(arrayList3.size(), "Location ", location.id, " has ", " TRs, exceeds max "), maxTrsPerLocation, ", skipping"), null);
                            }
                        }
                    }
                }
                if (obj != null) {
                    arrayList2.add(obj);
                }
            }
            Map map2 = MapsKt__MapsKt.toMap(arrayList2);
            obj = map2.isEmpty() ? null : map2;
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
