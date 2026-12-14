package com.amazon.rabbit.android.data.unifieddeliveryservices;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnifiedDeliveryServices.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/UnifiedDeliveryServices;", "", "deliveryLocation", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/DeliveryLocation;", "deliveryServices", "", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/DeliveryService;", "<init>", "(Lcom/amazon/rabbit/android/data/unifieddeliveryservices/DeliveryLocation;Ljava/util/List;)V", "getDeliveryLocation", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/DeliveryLocation;", "getDeliveryServices", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UnifiedDeliveryServices {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<ServiceType> LOCATION_SERVICES = SetsKt__SetsKt.setOf((Object[]) new ServiceType[]{ServiceType.ROOM_OF_CHOICE, ServiceType.INSIDE_ENTRYWAY});
    private final DeliveryLocation deliveryLocation;
    private final List<DeliveryService> deliveryServices;

    /* JADX INFO: compiled from: UnifiedDeliveryServices.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/UnifiedDeliveryServices$Companion;", "", "<init>", "()V", "LOCATION_SERVICES", "", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceType;", "getLOCATION_SERVICES", "()Ljava/util/Set;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set<ServiceType> getLOCATION_SERVICES() {
            return UnifiedDeliveryServices.LOCATION_SERVICES;
        }
    }

    public UnifiedDeliveryServices(DeliveryLocation deliveryLocation, List<DeliveryService> deliveryServices) {
        Intrinsics.checkNotNullParameter(deliveryServices, "deliveryServices");
        this.deliveryLocation = deliveryLocation;
        this.deliveryServices = deliveryServices;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UnifiedDeliveryServices copy$default(UnifiedDeliveryServices unifiedDeliveryServices, DeliveryLocation deliveryLocation, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            deliveryLocation = unifiedDeliveryServices.deliveryLocation;
        }
        if ((i2 & 2) != 0) {
            list = unifiedDeliveryServices.deliveryServices;
        }
        return unifiedDeliveryServices.copy(deliveryLocation, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DeliveryLocation getDeliveryLocation() {
        return this.deliveryLocation;
    }

    public final List<DeliveryService> component2() {
        return this.deliveryServices;
    }

    public final UnifiedDeliveryServices copy(DeliveryLocation deliveryLocation, List<DeliveryService> deliveryServices) {
        Intrinsics.checkNotNullParameter(deliveryServices, "deliveryServices");
        return new UnifiedDeliveryServices(deliveryLocation, deliveryServices);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnifiedDeliveryServices)) {
            return false;
        }
        UnifiedDeliveryServices unifiedDeliveryServices = (UnifiedDeliveryServices) other;
        return this.deliveryLocation == unifiedDeliveryServices.deliveryLocation && Intrinsics.areEqual(this.deliveryServices, unifiedDeliveryServices.deliveryServices);
    }

    public final DeliveryLocation getDeliveryLocation() {
        return this.deliveryLocation;
    }

    public final List<DeliveryService> getDeliveryServices() {
        return this.deliveryServices;
    }

    public int hashCode() {
        DeliveryLocation deliveryLocation = this.deliveryLocation;
        return this.deliveryServices.hashCode() + ((deliveryLocation == null ? 0 : deliveryLocation.hashCode()) * 31);
    }

    public String toString() {
        return "UnifiedDeliveryServices(deliveryLocation=" + this.deliveryLocation + ", deliveryServices=" + this.deliveryServices + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
