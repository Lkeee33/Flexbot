package com.amazon.nebulasdk.storage;

import com.amazon.nebulasdk.data.model.TrsSecureDeliveryCapabilities;
import com.amazon.nebulasdk.gateways.model.Location;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FailedNotRetriableGetSecretsStoreImpl.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\fH\u0016J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0012H\u0016J\u001c\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\fH\u0016J\b\u0010\u0014\u001a\u00020\nH\u0016R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/nebulasdk/storage/FailedNotRetriableGetSecretsStoreImpl;", "Lcom/amazon/nebulasdk/storage/FailedNotRetriableGetSecretsStore;", "<init>", "()V", "notRetriableLocationToTRs", "", "Lcom/amazon/nebulasdk/gateways/model/Location;", "", "", "add", "", "locationTrsSecureDeliveryCapabilitiesMap", "", "Lcom/amazon/nebulasdk/data/model/TrsSecureDeliveryCapabilities;", "shouldRequestSecrets", "", "location", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", "mapItem", "clear", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FailedNotRetriableGetSecretsStoreImpl implements FailedNotRetriableGetSecretsStore {
    private final Map<Location, Set<String>> notRetriableLocationToTRs = new LinkedHashMap();

    @Override // com.amazon.nebulasdk.storage.FailedNotRetriableGetSecretsStore
    public void add(Map<Location, TrsSecureDeliveryCapabilities> locationTrsSecureDeliveryCapabilitiesMap) {
        Intrinsics.checkNotNullParameter(locationTrsSecureDeliveryCapabilitiesMap, "locationTrsSecureDeliveryCapabilitiesMap");
        for (Map.Entry<Location, TrsSecureDeliveryCapabilities> entry : locationTrsSecureDeliveryCapabilitiesMap.entrySet()) {
            Location key = entry.getKey();
            List<String> trIds = entry.getValue().getTrIds();
            if (trIds != null) {
                Set<String> orDefault = this.notRetriableLocationToTRs.getOrDefault(key, new LinkedHashSet());
                orDefault.addAll(trIds);
                this.notRetriableLocationToTRs.put(key, orDefault);
            }
        }
    }

    @Override // com.amazon.nebulasdk.storage.FailedNotRetriableGetSecretsStore
    public void clear() {
        this.notRetriableLocationToTRs.clear();
    }

    @Override // com.amazon.nebulasdk.storage.FailedNotRetriableGetSecretsStore
    public boolean shouldRequestSecrets(Location location, List<String> trIds) {
        Intrinsics.checkNotNullParameter(location, "location");
        if (trIds == null) {
            return false;
        }
        Set<String> set = this.notRetriableLocationToTRs.get(location);
        if (set == null) {
            return true;
        }
        return !set.containsAll(trIds);
    }

    @Override // com.amazon.nebulasdk.storage.FailedNotRetriableGetSecretsStore
    public boolean shouldRequestSecrets(Map<Location, TrsSecureDeliveryCapabilities> mapItem) {
        Intrinsics.checkNotNullParameter(mapItem, "mapItem");
        if (mapItem.isEmpty()) {
            return false;
        }
        for (Map.Entry<Location, TrsSecureDeliveryCapabilities> entry : mapItem.entrySet()) {
            if (shouldRequestSecrets(entry.getKey(), entry.getValue().getTrIds())) {
                return true;
            }
        }
        return false;
    }
}
