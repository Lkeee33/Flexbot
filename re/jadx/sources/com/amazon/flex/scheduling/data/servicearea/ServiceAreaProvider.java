package com.amazon.flex.scheduling.data.servicearea;

import com.amazon.flex.scheduling.shared.models.AccessibilityInfo;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceAreaProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H&J\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/data/servicearea/ServiceAreaProvider;", "", "primaryServiceAreaId", "", "getPrimaryServiceAreaId", "()Ljava/lang/String;", "regionServiceAreas", "", "getRegionServiceAreas", "()Ljava/util/Map;", "openEnrollmentServiceAreas", "getOpenEnrollmentServiceAreas", "setPrimaryServiceArea", "", ShipperContainerMessagePayload.SERVICE_AREA_ID, "getServiceAreaDeliveryPostalCodes", "", "getAccessibilityInfo", "Lcom/amazon/flex/scheduling/shared/models/AccessibilityInfo;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ServiceAreaProvider {

    /* JADX INFO: compiled from: ServiceAreaProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static AccessibilityInfo getAccessibilityInfo(ServiceAreaProvider serviceAreaProvider, String serviceAreaId) {
            Intrinsics.checkNotNullParameter(serviceAreaId, "serviceAreaId");
            return ServiceAreaProvider.super.getAccessibilityInfo(serviceAreaId);
        }

        @Deprecated
        public static List<String> getServiceAreaDeliveryPostalCodes(ServiceAreaProvider serviceAreaProvider, String serviceAreaId) {
            Intrinsics.checkNotNullParameter(serviceAreaId, "serviceAreaId");
            return ServiceAreaProvider.super.getServiceAreaDeliveryPostalCodes(serviceAreaId);
        }
    }

    default AccessibilityInfo getAccessibilityInfo(String serviceAreaId) {
        Intrinsics.checkNotNullParameter(serviceAreaId, "serviceAreaId");
        return null;
    }

    Map<String, String> getOpenEnrollmentServiceAreas();

    String getPrimaryServiceAreaId();

    Map<String, String> getRegionServiceAreas();

    default List<String> getServiceAreaDeliveryPostalCodes(String serviceAreaId) {
        Intrinsics.checkNotNullParameter(serviceAreaId, "serviceAreaId");
        return null;
    }

    void setPrimaryServiceArea(String serviceAreaId);
}
