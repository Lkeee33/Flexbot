package com.amazon.rabbit.android.accessinformation.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.nebulasdk.core.SecureAccessCategory;
import com.amazon.nebulasdk.gateways.model.Location;
import com.amazon.nebulasdk.gateways.model.LocationType;
import com.amazon.nebulasdk.storage.GatewayServiceDaoDeviceAttributesListener;
import com.amazon.nebulasdk.utils.AccessPointTypeHelper;
import com.amazon.rabbit.platform.MessageBusConstant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneClickAccessAvailabilityCache.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nJ$\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006H\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/repository/OneClickAccessAvailabilityCache;", "Lcom/amazon/nebulasdk/storage/GatewayServiceDaoDeviceAttributesListener;", "<init>", "()V", "locationToAvailabilityMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/amazon/nebulasdk/gateways/model/Location;", "", "hasDeviceAttributes", "location", "(Lcom/amazon/nebulasdk/gateways/model/Location;)Ljava/lang/Boolean;", "onInsertedOrUpdated", "", MessageBusConstant.ATTRIBUTES, "", "", "onDeleted", "onDeletedAll", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OneClickAccessAvailabilityCache implements GatewayServiceDaoDeviceAttributesListener {
    public static final int $stable = 8;
    private final ConcurrentHashMap<Location, Boolean> locationToAvailabilityMap = new ConcurrentHashMap<>();

    @Inject
    public OneClickAccessAvailabilityCache() {
    }

    public final Boolean hasDeviceAttributes(Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        return this.locationToAvailabilityMap.get(location);
    }

    @Override // com.amazon.nebulasdk.storage.GatewayServiceDaoDeviceAttributesListener
    public void onDeleted(Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        this.locationToAvailabilityMap.remove(location);
    }

    @Override // com.amazon.nebulasdk.storage.GatewayServiceDaoDeviceAttributesListener
    public void onDeletedAll() {
        this.locationToAvailabilityMap.clear();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    @Override // com.amazon.nebulasdk.storage.GatewayServiceDaoDeviceAttributesListener
    public void onInsertedOrUpdated(Location location, Map<String, String> attributes) {
        boolean z2;
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        if (location.type != LocationType.PLACE) {
            return;
        }
        String str = attributes.get("ACCESS_POINT_TYPE");
        if (str == null) {
            str = "";
        }
        if (SecureAccessCategory.ONE_CLICK_ACCESS.contains(AccessPointTypeHelper.getAccessPointTypeOrDefault(str))) {
            ConcurrentHashMap<Location, Boolean> concurrentHashMap = this.locationToAvailabilityMap;
            if (str.length() <= 0) {
                Boolean bool = this.locationToAvailabilityMap.get(location);
                z2 = bool != null ? bool.booleanValue() : false;
            }
            concurrentHashMap.put(location, Boolean.valueOf(z2));
        }
    }
}
