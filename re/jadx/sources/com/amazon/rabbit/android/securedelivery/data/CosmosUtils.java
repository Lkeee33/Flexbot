package com.amazon.rabbit.android.securedelivery.data;

import com.amazon.nebulasdk.data.model.TrsSecureDeliveryCapabilities;
import com.amazon.nebulasdk.gateways.model.Location;
import com.amazon.nebulasdk.operationmanagers.OperationManager;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: CosmosUtils.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ\"\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0014\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/data/CosmosUtils;", "", "getListOfLocationToTRIdAndCapabilitiesMaps", "", "", "Lcom/amazon/nebulasdk/gateways/model/Location;", "Lcom/amazon/nebulasdk/data/model/TrsSecureDeliveryCapabilities;", "rabbitMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "getLocationToTrIdAndCapabilitiesMap", "cacheAccessInstructions", "", "operationManager", "Lcom/amazon/nebulasdk/operationmanagers/OperationManager;", "Companion", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CosmosUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String LEAVE_GARAGE_OPEN = "LEAVE_GARAGE_OPEN";

    /* JADX INFO: compiled from: CosmosUtils.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/data/CosmosUtils$Companion;", "", "<init>", "()V", "LEAVE_GARAGE_OPEN", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String LEAVE_GARAGE_OPEN = "LEAVE_GARAGE_OPEN";

        private Companion() {
        }
    }

    void cacheAccessInstructions(OperationManager operationManager);

    List<Map<Location, TrsSecureDeliveryCapabilities>> getListOfLocationToTRIdAndCapabilitiesMaps(RabbitMetric rabbitMetric);

    Map<Location, TrsSecureDeliveryCapabilities> getLocationToTrIdAndCapabilitiesMap();
}
