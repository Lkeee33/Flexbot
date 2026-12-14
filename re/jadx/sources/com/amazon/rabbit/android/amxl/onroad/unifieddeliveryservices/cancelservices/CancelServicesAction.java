package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.cancelservices;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.data.unifieddeliveryservices.ServiceType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CancelServicesAnalyzer.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/cancelservices/CancelServicesAction;", "", "<init>", "()V", "LaunchCancelServices", "FinishCancelServices", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/cancelservices/CancelServicesAction$FinishCancelServices;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/cancelservices/CancelServicesAction$LaunchCancelServices;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CancelServicesAction {

    /* JADX INFO: compiled from: CancelServicesAnalyzer.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0003J%\u0010\f\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0004HÖ\u0081\u0004R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/cancelservices/CancelServicesAction$FinishCancelServices;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/cancelservices/CancelServicesAction;", "packageIdToSelectedServices", "", "", "", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceType;", "<init>", "(Ljava/util/Map;)V", "getPackageIdToSelectedServices", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FinishCancelServices extends CancelServicesAction {
        private final Map<String, List<ServiceType>> packageIdToSelectedServices;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public FinishCancelServices(Map<String, ? extends List<? extends ServiceType>> packageIdToSelectedServices) {
            super(null);
            Intrinsics.checkNotNullParameter(packageIdToSelectedServices, "packageIdToSelectedServices");
            this.packageIdToSelectedServices = packageIdToSelectedServices;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FinishCancelServices copy$default(FinishCancelServices finishCancelServices, Map map, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                map = finishCancelServices.packageIdToSelectedServices;
            }
            return finishCancelServices.copy(map);
        }

        public final Map<String, List<ServiceType>> component1() {
            return this.packageIdToSelectedServices;
        }

        public final FinishCancelServices copy(Map<String, ? extends List<? extends ServiceType>> packageIdToSelectedServices) {
            Intrinsics.checkNotNullParameter(packageIdToSelectedServices, "packageIdToSelectedServices");
            return new FinishCancelServices(packageIdToSelectedServices);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FinishCancelServices) && Intrinsics.areEqual(this.packageIdToSelectedServices, ((FinishCancelServices) other).packageIdToSelectedServices);
        }

        public final Map<String, List<ServiceType>> getPackageIdToSelectedServices() {
            return this.packageIdToSelectedServices;
        }

        public int hashCode() {
            return this.packageIdToSelectedServices.hashCode();
        }

        public String toString() {
            return DoubleList$$ExternalSyntheticOutline1.m("FinishCancelServices(packageIdToSelectedServices=", CrashDetailKeys.CLOSED_PARENTHESIS, this.packageIdToSelectedServices);
        }
    }

    /* JADX INFO: compiled from: CancelServicesAnalyzer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/cancelservices/CancelServicesAction$LaunchCancelServices;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/cancelservices/CancelServicesAction;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchCancelServices extends CancelServicesAction {
        public static final LaunchCancelServices INSTANCE = new LaunchCancelServices();

        private LaunchCancelServices() {
            super(null);
        }
    }

    private CancelServicesAction() {
    }

    public /* synthetic */ CancelServicesAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
