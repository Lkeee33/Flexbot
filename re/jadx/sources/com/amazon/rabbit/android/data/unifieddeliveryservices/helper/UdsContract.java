package com.amazon.rabbit.android.data.unifieddeliveryservices.helper;

import com.amazon.rabbit.android.data.unifieddeliveryservices.ServiceContract;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UdsDocumentConverterHelper.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0005HÆ\u0003J/\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0006HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/helper/UdsContract;", "", "deliveryLocation", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/helper/UdsContractLocation;", "deliveryServices", "", "", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceContract;", "<init>", "(Lcom/amazon/rabbit/android/data/unifieddeliveryservices/helper/UdsContractLocation;Ljava/util/Map;)V", "getDeliveryLocation", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/helper/UdsContractLocation;", "getDeliveryServices", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class UdsContract {
    private final UdsContractLocation deliveryLocation;
    private final Map<String, ServiceContract> deliveryServices;

    public UdsContract(UdsContractLocation udsContractLocation, Map<String, ServiceContract> map) {
        this.deliveryLocation = udsContractLocation;
        this.deliveryServices = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UdsContract copy$default(UdsContract udsContract, UdsContractLocation udsContractLocation, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            udsContractLocation = udsContract.deliveryLocation;
        }
        if ((i2 & 2) != 0) {
            map = udsContract.deliveryServices;
        }
        return udsContract.copy(udsContractLocation, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UdsContractLocation getDeliveryLocation() {
        return this.deliveryLocation;
    }

    public final Map<String, ServiceContract> component2() {
        return this.deliveryServices;
    }

    public final UdsContract copy(UdsContractLocation deliveryLocation, Map<String, ServiceContract> deliveryServices) {
        return new UdsContract(deliveryLocation, deliveryServices);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UdsContract)) {
            return false;
        }
        UdsContract udsContract = (UdsContract) other;
        return Intrinsics.areEqual(this.deliveryLocation, udsContract.deliveryLocation) && Intrinsics.areEqual(this.deliveryServices, udsContract.deliveryServices);
    }

    public final UdsContractLocation getDeliveryLocation() {
        return this.deliveryLocation;
    }

    public final Map<String, ServiceContract> getDeliveryServices() {
        return this.deliveryServices;
    }

    public int hashCode() {
        UdsContractLocation udsContractLocation = this.deliveryLocation;
        int iHashCode = (udsContractLocation == null ? 0 : udsContractLocation.hashCode()) * 31;
        Map<String, ServiceContract> map = this.deliveryServices;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "UdsContract(deliveryLocation=" + this.deliveryLocation + ", deliveryServices=" + this.deliveryServices + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
