package com.amazon.rabbit.android.data.unifieddeliveryservices;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnifiedDeliveryServices.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/DeliveryService;", "", "serviceType", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceType;", "serviceContract", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceContract;", "serviceResult", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceResult;", "<init>", "(Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceType;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceContract;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceResult;)V", "getServiceType", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceType;", "getServiceContract", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceContract;", "getServiceResult", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceResult;", "setServiceResult", "(Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceResult;)V", "isServiceFailed", "", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeliveryService {
    private final ServiceContract serviceContract;
    private ServiceResult serviceResult;
    private final ServiceType serviceType;

    public DeliveryService(ServiceType serviceType, ServiceContract serviceContract, ServiceResult serviceResult) {
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        Intrinsics.checkNotNullParameter(serviceContract, "serviceContract");
        Intrinsics.checkNotNullParameter(serviceResult, "serviceResult");
        this.serviceType = serviceType;
        this.serviceContract = serviceContract;
        this.serviceResult = serviceResult;
    }

    public static /* synthetic */ DeliveryService copy$default(DeliveryService deliveryService, ServiceType serviceType, ServiceContract serviceContract, ServiceResult serviceResult, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            serviceType = deliveryService.serviceType;
        }
        if ((i2 & 2) != 0) {
            serviceContract = deliveryService.serviceContract;
        }
        if ((i2 & 4) != 0) {
            serviceResult = deliveryService.serviceResult;
        }
        return deliveryService.copy(serviceType, serviceContract, serviceResult);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ServiceType getServiceType() {
        return this.serviceType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ServiceContract getServiceContract() {
        return this.serviceContract;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ServiceResult getServiceResult() {
        return this.serviceResult;
    }

    public final DeliveryService copy(ServiceType serviceType, ServiceContract serviceContract, ServiceResult serviceResult) {
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        Intrinsics.checkNotNullParameter(serviceContract, "serviceContract");
        Intrinsics.checkNotNullParameter(serviceResult, "serviceResult");
        return new DeliveryService(serviceType, serviceContract, serviceResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryService)) {
            return false;
        }
        DeliveryService deliveryService = (DeliveryService) other;
        return this.serviceType == deliveryService.serviceType && Intrinsics.areEqual(this.serviceContract, deliveryService.serviceContract) && Intrinsics.areEqual(this.serviceResult, deliveryService.serviceResult);
    }

    public final ServiceContract getServiceContract() {
        return this.serviceContract;
    }

    public final ServiceResult getServiceResult() {
        return this.serviceResult;
    }

    public final ServiceType getServiceType() {
        return this.serviceType;
    }

    public int hashCode() {
        return this.serviceResult.hashCode() + ((this.serviceContract.hashCode() + (this.serviceType.hashCode() * 31)) * 31);
    }

    public final boolean isServiceFailed() {
        return Intrinsics.areEqual(this.serviceResult.getStatus(), "Failed");
    }

    public final void setServiceResult(ServiceResult serviceResult) {
        Intrinsics.checkNotNullParameter(serviceResult, "<set-?>");
        this.serviceResult = serviceResult;
    }

    public String toString() {
        return "DeliveryService(serviceType=" + this.serviceType + ", serviceContract=" + this.serviceContract + ", serviceResult=" + this.serviceResult + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
