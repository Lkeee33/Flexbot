package com.amazon.nebulasdk.storage;

import com.amazon.nebulasdk.data.model.TrsSecureDeliveryCapabilities;
import com.amazon.nebulasdk.gateways.model.Location;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: FailedNotRetriableGetSecretsStore.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H&J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH&J\u001c\u0010\b\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H&J\b\u0010\u000f\u001a\u00020\u0003H&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/storage/FailedNotRetriableGetSecretsStore;", "", "add", "", "locationTrsSecureDeliveryCapabilitiesMap", "", "Lcom/amazon/nebulasdk/gateways/model/Location;", "Lcom/amazon/nebulasdk/data/model/TrsSecureDeliveryCapabilities;", "shouldRequestSecrets", "", "location", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", "", "mapItem", "clear", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FailedNotRetriableGetSecretsStore {
    void add(Map<Location, TrsSecureDeliveryCapabilities> locationTrsSecureDeliveryCapabilitiesMap);

    void clear();

    boolean shouldRequestSecrets(Location location, List<String> trIds);

    boolean shouldRequestSecrets(Map<Location, TrsSecureDeliveryCapabilities> mapItem);
}
