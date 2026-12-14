package com.amazon.nebulasdk.storage;

import com.amazon.nebulasdk.gateways.model.Location;
import com.amazon.rabbit.platform.MessageBusConstant;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: GatewayServiceDaoDeviceAttributesListener.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/storage/GatewayServiceDaoDeviceAttributesListener;", "", "onInsertedOrUpdated", "", "location", "Lcom/amazon/nebulasdk/gateways/model/Location;", MessageBusConstant.ATTRIBUTES, "", "", "onDeleted", "onDeletedAll", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GatewayServiceDaoDeviceAttributesListener {
    void onDeleted(Location location);

    void onDeletedAll();

    void onInsertedOrUpdated(Location location, Map<String, String> attributes);
}
